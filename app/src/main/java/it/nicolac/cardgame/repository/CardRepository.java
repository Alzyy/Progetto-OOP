package it.nicolac.cardgame.repository;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.model.enums.CardRarity;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class CardRepository {
    

    private static CardRepository instance;
    private final ConcurrentHashMap<CardRarity, List<Card>> cardsByRarity = new ConcurrentHashMap<>();

    public CardRepository() {
        loadCards();
    }


    private void loadCards() {
        App.LOGGER.info("Loading cards from classpath resource: /cards.json");
        ObjectMapper mapper = new ObjectMapper();
        TypeReference<Map<String, List<Map<String, Object>>>> typeRef = new TypeReference<>() {}; 
        //prima mappa è la rarità, la lista è perchè una rarità ha più carte, map<string,object> sono gli attributi della carta.

        Map<String, List<Map<String,Object>>> cardData;
        try (InputStream input = getClass().getResourceAsStream("/cards.json")) {
            if (input == null) {
                throw new IllegalStateException("Missing classpath resource: /cards.json");
            }
            cardData = mapper.readValue(input, typeRef);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read /cards.json", e);
        }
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

    public Card getRandomCardByRarity(CardRarity rarity) {
        List<Card> cards = getCardsByRarity(rarity);
        if (cards.isEmpty()) {
            throw new IllegalArgumentException("No cards found for rarity: " + rarity);
        }
        int randomIndex = ThreadLocalRandom.current().nextInt(cards.size());
        return cards.get(randomIndex);
    }

    public Card getRandomCard() {
        List<Card> allCards = getAllCards();
        if (allCards.isEmpty()) {
            throw new IllegalStateException("No cards available");
        }
        int randomIndex = ThreadLocalRandom.current().nextInt(allCards.size());
        return allCards.get(randomIndex);
    }

    public static CardRepository getInstance() {
        if (instance == null) {
            synchronized (CardRepository.class) {
                if (instance == null) {
                    instance = new CardRepository();
                }
            }
        }
        return instance;
    }
}
