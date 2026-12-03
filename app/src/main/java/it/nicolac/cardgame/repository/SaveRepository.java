package it.nicolac.cardgame.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import it.nicolac.cardgame.model.save.PlayerSave;
import tools.jackson.databind.ObjectMapper;

public class SaveRepository {

    private static final Path SAVE_JSON_PATH = Path.of(System.getProperty("user.home") + "/.cardgame", "save.json");


    private final ObjectMapper objMapper = new ObjectMapper();

    public void save(PlayerSave playerSave) throws IOException {
        Files.createDirectories(SAVE_JSON_PATH.getParent());
        objMapper.writeValue(SAVE_JSON_PATH.toFile(), playerSave);
    }

    public PlayerSave load() throws IOException {
        if (Files.exists(SAVE_JSON_PATH)) {
            return objMapper.readValue(SAVE_JSON_PATH.toFile(), PlayerSave.class);
        }
        return null;
    }
}
