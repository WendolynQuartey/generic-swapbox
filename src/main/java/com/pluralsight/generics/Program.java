package com.pluralsight.generics;

public class Program {
    public static void main(String[] args) {
        SwapBox<String> words = new SwapBox<>("coffee", "tea");
        SwapBox<Integer> scores = new SwapBox<>(85, 92);
        SwapBox<Double> prices = new SwapBox<>(4.99, 9.49);

        System.out.println(words.describe());
        words.swap();
        System.out.println(words.describe());

        System.out.println(scores.describe());
        scores.swap();
        System.out.println(scores.describe());

        System.out.println(prices.describe());
        prices.swap();
        System.out.println(prices.describe());
    }
}
