package com.assessment.lab1.benchmark;

import java.util.*;

public class CollectionsBenchmark {

    private static final int SIZE = 1000;

    public static void main(String[] args) {

        benchmarkArrayList();
        benchmarkLinkedList();
        benchmarkHashSet();
        benchmarkTreeSet();
    }

    private static void benchmarkArrayList() {

        List<String> list = new ArrayList<>();

        runBenchmark("ArrayList", list);
    }

    private static void benchmarkLinkedList() {

        List<String> list = new LinkedList<>();

        runBenchmark("LinkedList", list);
    }

    private static void benchmarkHashSet() {

        Set<String> set = new HashSet<>();

        runBenchmark("HashSet", set);
    }

    private static void benchmarkTreeSet() {

        Set<String> set = new TreeSet<>();

        runBenchmark("TreeSet", set);
    }

    private static void runBenchmark(
            String collectionName,
            Collection<String> collection) {

        long startInsert = System.nanoTime();

        for (int i = 1; i <= SIZE; i++) {
            collection.add("SKU-" + i);
        }

        long endInsert = System.nanoTime();

        long startLookup = System.nanoTime();

        collection.contains("SKU-500");

        long endLookup = System.nanoTime();

        long startIteration = System.nanoTime();

        for (String sku : collection) {
            // iterate
        }

        long endIteration = System.nanoTime();

        System.out.println("\n==== " + collectionName + " ====");

        System.out.println(
                "Insertion: "
                        + (endInsert - startInsert)
                        + " ns"
        );

        System.out.println(
                "Lookup: "
                        + (endLookup - startLookup)
                        + " ns"
        );

        System.out.println(
                "Iteration: "
                        + (endIteration - startIteration)
                        + " ns"
        );
    }
}