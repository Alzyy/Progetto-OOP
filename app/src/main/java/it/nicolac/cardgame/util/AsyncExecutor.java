package it.nicolac.cardgame.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public class AsyncExecutor {

    private AsyncExecutor instance = null;

    private final ExecutorService executor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() / 2 , new ThreadFactory() {
        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r);
            t.setName("CardGame-AsyncExecutor-" + t.threadId());
            t.setDaemon(true);
            return t;
        }
    });

    public void execute(Runnable task) {
        executor.submit(task);
    }

    public void shutdown() {

        executor.shutdown();
    }

    public AsyncExecutor getInstance() {
        if(instance == null) {
            instance = new AsyncExecutor();
        }
        return instance;
    }

    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return executor.awaitTermination(timeout, unit);
    }

    public void shutdownNow() {
        executor.shutdownNow();
    }
}
