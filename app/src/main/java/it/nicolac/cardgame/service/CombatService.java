package it.nicolac.cardgame.service;

import it.nicolac.cardgame.model.Card;
import it.nicolac.cardgame.repository.CardRepository;

import java.util.concurrent.ConcurrentHashMap;

public class CombatService {
    

    private final ConcurrentHashMap<Card, Card> combatPairs;
    private final CardRepository repo;

    public CombatService(CardRepository repo) {
        this.repo = CardRepository.getInstance();
        this.combatPairs = new ConcurrentHashMap<>();
    }


    public void startCombat(Card playerCard, Card enemyCard) {
        // TODO: la logica
    }



    
}
