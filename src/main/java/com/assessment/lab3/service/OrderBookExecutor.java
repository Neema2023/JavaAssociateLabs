package com.assessment.lab3.service;

import com.assessment.lab3.model.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class OrderBookExecutor {

    private final ExecutorService executor =
            Executors.newFixedThreadPool(
                    Runtime.getRuntime().availableProcessors()
            );

    public Future<String> matchAsync(Order buy, Order sell) {

        return executor.submit(() -> {

            Thread.sleep(50); // simulate processing time

            return "Matched: " + buy.getId() + " ↔ " + sell.getId();
        });
    }

    public List<String> runMatching() throws Exception {

        List<Order> buys = new ArrayList<>();
        List<Order> sells = new ArrayList<>();
        List<Future<String>> futures = new ArrayList<>();

        // create sample orders
        for (int i = 1; i <= 10; i++) {
            buys.add(new Order("B" + i, Order.Type.BUY, 100));
            sells.add(new Order("S" + i, Order.Type.SELL, 100));
        }

        // submit tasks
        for (int i = 0; i < 10; i++) {
            futures.add(matchAsync(buys.get(i), sells.get(i)));
        }

        // collect results
        List<String> results = new ArrayList<>();

        for (Future<String> f : futures) {
            try {
                results.add(f.get());
            } catch (ExecutionException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        executor.shutdown();

        return results;
    }

    public static void main(String[] args) throws Exception {

        OrderBookExecutor engine = new OrderBookExecutor();

        List<String> results = engine.runMatching();

        results.forEach(System.out::println);

        System.out.println("Throughput: " + results.size() + " matches completed");
    }
}