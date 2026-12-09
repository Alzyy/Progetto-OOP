package it.nicolac.cardgame.app;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import it.nicolac.cardgame.repository.CardRepository;
import it.nicolac.cardgame.repository.ItemRepository;
import it.nicolac.cardgame.repository.SaveRepository;
import it.nicolac.cardgame.ui.dialog.MainMenu;
import it.nicolac.cardgame.util.AsyncExecutor;

public class App {
    public static final AsyncExecutor asyncExecutor = new AsyncExecutor();

    public static final Logger LOGGER = LogManager.getLogger(App.class);

    private final CardRepository cardRepository;
    private final ItemRepository itemRepository;
    private final SaveRepository saveRepository;

    public App() {
        this.cardRepository = new CardRepository();
        this.saveRepository = new SaveRepository();
        this.itemRepository = new ItemRepository();
        MainMenu mainMenu = new MainMenu(saveRepository);
    }

    public static void main(String[] args) {
        App app = new App();
        LOGGER.info("Application started.");
    }
}
