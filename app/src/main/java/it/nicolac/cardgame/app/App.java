package it.nicolac.cardgame.app;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import it.nicolac.cardgame.repository.CardRepository;

public class App {

    public static final Logger LOGGER = LogManager.getLogger(App.class);
    public static final ExecutorService EXECUTOR_SERVICE = Executors.newVirtualThreadPerTaskExecutor();

    private final CardRepository cardRepository;

    public App() {
        this.cardRepository = new CardRepository();
    
    }

    public static void main(String[] args) {
        App app = new App();
        LOGGER.info("Application started.");
    }
}
