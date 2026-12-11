package it.nicolac.cardgame.model;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

import it.nicolac.cardgame.repository.CombatRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class Combat {
    
    
    private final UUID uuid;
    private final Card attacker;
    private final Card opponent;

    private boolean lastAttackWasAttacker = false;


    @Getter @Setter
    private Card winner;

    @Getter @Setter
    private long gainedExp;


    public Combat(UUID uuid, Card attacker, Card opponent) {
        this.uuid = uuid;
        this.attacker = attacker;
        this.opponent = opponent;
    }

    private void win(Card winner) {
        setWinner(winner);
        gainedExp = ThreadLocalRandom.current().nextInt(50, 151);
        winner.addExp(gainedExp);
        CombatRepository.getInstance().logCombat(String.format("(%s) %s vs %s - Winner: %s", uuid.toString(), attacker.getName(), opponent.getName(), winner.getName()));
    }

    public void attack() {
        if(winner != null ) return;

        if(lastAttackWasAttacker) {
            if(hit(opponent, attacker) == 0) {
                win(opponent);
                lastAttackWasAttacker = !lastAttackWasAttacker;
                return;
            }
        }  

        if(hit(attacker, opponent) == 0) {
            win(attacker);
        }
        lastAttackWasAttacker = !lastAttackWasAttacker;
    }

    private int hit(Card attacker, Card defender) {
        double roll = ThreadLocalRandom.current().nextDouble(0.0, 1.0);
        int baseDamage = Math.max(0, attacker.getAtk() - defender.getDef());
        int damage = 0;

        if (roll <= 0.2) { // 20 % di possibilità
            damage = baseDamage * 2; 
        } else if (roll <= 0.7) { // da 0.2 a 0.7, il 50 %, colpo normale
            damage = baseDamage;
        } // il resto, 30 % è miss

        defender.setHealth(Math.max(0, defender.getHealth() - damage));
        return defender.getHealth();
    }


}


