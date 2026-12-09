package it.nicolac.cardgame.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import it.nicolac.cardgame.model.save.PlayerSave;
import tools.jackson.databind.ObjectMapper;

public class SaveRepository {

    private static final Path SAVE_JSON_PATH = Path.of(System.getProperty("user.home") + "/.cardgame", "save.json");

    public static final PlayerSave EMPTY = new PlayerSave(new ArrayList<>(), new ArrayList<>());
    
    private final ObjectMapper objMapper = new ObjectMapper();

    public void save(PlayerSave playerSave) throws IOException {
        Files.createDirectories(SAVE_JSON_PATH.getParent());
        objMapper.writeValue(SAVE_JSON_PATH.toFile(), playerSave);
    }

    public PlayerSave load() throws IOException {
        if (Files.exists(SAVE_JSON_PATH)) {
            return objMapper.readValue(SAVE_JSON_PATH.toFile(), PlayerSave.class);
        }
        return EMPTY;
    }
    public boolean doesSaveExist() {
        return Files.exists(SAVE_JSON_PATH);
    }
}
