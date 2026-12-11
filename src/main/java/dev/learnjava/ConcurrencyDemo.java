package dev.learnjava;

import java.util.concurrent.*;

public final class ConcurrencyDemo {
    private ConcurrencyDemo() {}
    private static int synchronizedCounter;
    private static synchronized void increment() { synchronizedCounter++; }

    public static void run() throws Exception {
        BasicsDemo.heading("15. Threads, executors and CompletableFuture");
        Thread thread = new Thread(() -> System.out.println("Runnable on " + Thread.currentThread().getName()));
        thread.start();
        thread.join();

        synchronizedCounter = 0;
        try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
            Future<Integer> future = executor.submit(() -> 20 + 22);
            for (int i = 0; i < 100; i++) increment();
            System.out.println("Future result=" + future.get() + ", synchronized counter=" + synchronizedCounter);
        }
        String asyncResult = CompletableFuture.supplyAsync(() -> "async")
                .thenApply(String::toUpperCase).get();
        System.out.println("CompletableFuture=" + asyncResult);
    }
}
