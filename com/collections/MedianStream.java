package com.collections;
import java.util.*;

public class MedianStream {

    public static void main(String[] args) {

        PriorityQueue<Integer> small =
            new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> large =
            new PriorityQueue<>();

        int[] arr = {10,20,30,40,50};

        for (int n : arr) {

            small.add(n);
            large.add(small.poll());

            if (large.size() > small.size()) {
                small.add(large.poll());
            }

            double median;

            if (small.size() == large.size()) {
                median = ((double) small.peek() + large.peek()) / 2;
            } else {
                median = small.peek();
            }

            System.out.println(n + " -> " + median);
        }
    }
}
