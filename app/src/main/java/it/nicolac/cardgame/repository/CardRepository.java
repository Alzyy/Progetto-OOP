package it.nicolac.cardgame.repository;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.model.enums.CardRarity;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class CardRepository {
    

    private final File CARD_JSON;


    private final ConcurrentHashMap<CardRarity, List<Card>> cardsByRarity = new ConcurrentHashMap<>();

    public CardRepository() {
        CARD_JSON = new File(getClass().getResource("/cards.json").getFile());
        loadCards();
    }


    private void loadCards() {
        App.LOGGER.info("Loading cards from JSON file: " + CARD_JSON);
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<Map<String, List<Map<String, Object>>>> typeRef = new TypeReference<>() {}; 
        //prima mappa è la rarità, la lista è perchè una rarità ha più carte, map<string,object> sono gli attributi della carta.

        Map<String, List<Map<String,Object>>> cardData = mapper.readValue(CARD_JSON, typeRef);
        int index = 0;

        for(var rarity : cardData.entrySet()) {
            for (var card : rarity.getValue()) {
                Card cardObj = new Card(
                    (String) card.get("sprite"),
                    (String) card.get("name"),
                    (String) card.get("description"),
                    CardRarity.valueOf(rarity.getKey().toUpperCase()),
                    (Integer) card.get("health"),
                    0, // ogni carta parte da 0
                    0, // ogni carta parte da 0
                    (Integer) card.get("attack"),
                    (Integer) card.get("defense")
                );
                cardsByRarity.computeIfAbsent(cardObj.getRarity(), k -> new ArrayList<>()).add(cardObj);
                index++;
            }
        }
        App.LOGGER.info("Loaded " + index + " cards");
    }



    public List<Card> getCardsByRarity(CardRarity rarity) {
        return cardsByRarity.getOrDefault(rarity, new ArrayList<>());
    }

    public List<Card> getAllCards() {
        List<Card> allCards = new ArrayList<>();
        for (List<Card> cards : cardsByRarity.values()) {
            allCards.addAll(cards);
        }
        return allCards;
    }


    public Optional<Card> getCardByName(String name) {
        for (List<Card> cards : cardsByRarity.values()) {
            for (Card card : cards) {
                if (card.getName().equalsIgnoreCase(name)) {
                    return Optional.of(card);
                }
            }   
        }
        return Optional.empty();
    }

}
