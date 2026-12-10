package it.nicolac.cardgame.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;

import it.nicolac.cardgame.app.App;
import it.nicolac.cardgame.model.save.PlayerSave;
import tools.jackson.databind.ObjectMapper;

public class SaveRepository {

    private static SaveRepository instance;

    private static final Path SAVE_JSON_PATH = Path.of(System.getProperty("user.home") + "/.cardgame", "save.json");

    public static final PlayerSave EMPTY = new PlayerSave(new ArrayList<>(), new HashMap<>());
    
    private final ObjectMapper objMapper = new ObjectMapper();

    public void save(PlayerSave playerSave) throws IOException {
        App.LOGGER.info("Saving player data to: " + SAVE_JSON_PATH.toString());
        Files.createDirectories(SAVE_JSON_PATH.getParent());
        objMapper.writeValue(SAVE_JSON_PATH.toFile(), playerSave);
    }

    @SuppressWarnings("null")
    public PlayerSave load() {
        App.LOGGER.info("Loading player data from: {}", SAVE_JSON_PATH.toString());

        if(!Files.exists(SAVE_JSON_PATH)) {
            App.LOGGER.warn("Save file does not exist. Returning empty save.");
            return EMPTY;
        }

        try {
            PlayerSave playerSave = objMapper.readValue(SAVE_JSON_PATH.toFile(), PlayerSave.class);
            App.LOGGER.info("Loaded player data successfully.");
            return playerSave;
        } catch (Exception e) {
            App.LOGGER.error("Failed to load player data from {}: {} ", SAVE_JSON_PATH.toString(), e);
            return EMPTY;
        }
    }

    public void createNewSave() {
        App.asyncExecutor.execute(() -> {
            try {
                save(EMPTY);
            } catch (IOException e) {
                throw new RuntimeException("Failed to create a new save file.", e);
            }
        });
    }

    public boolean doesSaveExist() {
        return Files.exists(SAVE_JSON_PATH);
    }
    
    public static SaveRepository getInstance() {
        if(instance == null) {
            synchronized (SaveRepository.class) {
                if(instance == null) {
                    instance = new SaveRepository();
                }
            }
        }
        return instance;
    }
}
