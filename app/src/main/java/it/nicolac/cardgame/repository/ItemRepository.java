package it.nicolac.cardgame.repository;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.Item;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class ItemRepository {
    

    private static ItemRepository instance;

    private final ConcurrentHashMap<String, Item> items = new ConcurrentHashMap<>();
    
    public ItemRepository() {
        loadItems();
    }

    private void loadItems() {
        App.LOGGER.info("Loading items from classpath resource: /items.json");
        ObjectMapper mapper = new ObjectMapper();

        TypeReference<Map<String, Map<String, Object>>> typeRef = new TypeReference<>() {};

        Map<String, Map<String,Object>> itemData;
        try (InputStream input = getClass().getResourceAsStream("/items.json")) {
            if (input == null) {
                throw new IllegalStateException("Missing classpath resource: /items.json");
            }
            itemData = mapper.readValue(input, typeRef);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read /items.json", e);
        }
        int index = 0;

        for (var itemAttr : itemData.values()) {
            Item itemObj = new Item(
                (String) itemAttr.get("internal_id"),
                (String) itemAttr.get("name"),
                (String) itemAttr.get("sprite"),
                (String) itemAttr.get("description")
            );
            items.put(itemObj.getInternalId(), itemObj);
            index++;
        }
        App.LOGGER.info("Loaded " + index + " items");
        
    }


    public static ItemRepository getInstance() {
        if(instance == null) {
            synchronized (ItemRepository.class) {
                if(instance == null) {
                    instance = new ItemRepository();
                }
            }
        }
        return instance;
    }
}


