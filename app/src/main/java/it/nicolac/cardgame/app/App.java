package it.nicolac.cardgame.app;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import it.nicolac.cardgame.repository.CardRepository;
import it.nicolac.cardgame.repository.ItemRepository;

public class App {

    public static final Logger LOGGER = LogManager.getLogger(App.class);
    public static final ExecutorService EXECUTOR_SERVICE = Executors.newVirtualThreadPerTaskExecutor();

    private final CardRepository cardRepository;
    private final ItemRepository itemRepository;

    public App() {
        this.cardRepository = new CardRepository();
        this.itemRepository = new ItemRepository();
    }

    public static void main(String[] args) {
        App app = new App();
        LOGGER.info("Application started.");
    }
}
