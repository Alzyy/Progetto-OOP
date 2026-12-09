package it.nicolac.cardgame.repository;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;

import it.nicolac.cardgame.app.App;

public class CombatRepository {


    private static CombatRepository instance;

    private final File combatLogs = new File(System.getProperty("user.dir") + ".cardgame" + File.separator + "combat.log");



    public CombatRepository() {
        load();
    }


    private void load() {
        if(!combatLogs.exists()) {
            try {
                App.LOGGER.info("Creating combat log directory: " + combatLogs.getAbsolutePath());
                combatLogs.mkdirs();
            } catch (Exception e) {
                App.LOGGER.error("Failed to create combat log directory: " + combatLogs.getAbsolutePath(), e);
                throw new RuntimeException("Failed to create combat log directory.", e);
            }
        }
    }

    public void logCombat(String combatLog) {
        // combat log format = (%uuid) %c1 vs %c2 - Winner: %winner
        // Example: (123e4567-e89b-12d3-a456-426614174000) Fireball vs Icebolt - Winner: Fireball
        try {
            Files.writeString(combatLogs.toPath(), combatLog, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write combat log.", e);
        }
    }


    public static CombatRepository getInstance() {
        if(instance == null) {
            instance = new CombatRepository();
        }
        return instance;
    }

    
}
