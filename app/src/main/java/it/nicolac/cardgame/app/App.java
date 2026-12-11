package it.nicolac.cardgame.app;


import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import it.nicolac.cardgame.model.Player;
import it.nicolac.cardgame.model.save.PlayerSave;
import it.nicolac.cardgame.repository.SaveRepository;
import it.nicolac.cardgame.service.CombatService;
import it.nicolac.cardgame.ui.menu.LoadMenu;
import it.nicolac.cardgame.util.AsyncExecutor;
import lombok.Getter;
import lombok.Setter;

public class App {
    public static final AsyncExecutor asyncExecutor = new AsyncExecutor();

    public static final Logger LOGGER = LogManager.getLogger(App.class);

    @Getter @Setter
    private static Player player = new Player(SaveRepository.EMPTY);
    

    @Getter
    private CombatService combatService;
    public App() {
        new CombatService();
        new LoadMenu();
    }

    public static void main(String[] args) {
        new App();
        LOGGER.info("Application started.");
    }


    public static void shutdown() {
        PlayerSave save = player.toPlayerSave();
        try {
            LOGGER.info("Shutting down, saving player data");
            SaveRepository.getInstance().save(save);
        } catch (Exception e) {
            LOGGER.error("Error saving player data: " + e.getMessage(), e);
        }

        LOGGER.info("Shutting down async executor.");
        asyncExecutor.shutdown();
        try {
            if(!asyncExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                LOGGER.warn("Async executor did not terminate in the specified time.");
                asyncExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            LOGGER.error("Async executor termination interrupted: " + e.getMessage(), e);
            asyncExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        LOGGER.info("Application shutdown.");
        System.exit(0);
    }
}
