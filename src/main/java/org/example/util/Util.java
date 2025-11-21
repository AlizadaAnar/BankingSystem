package org.example.util;

import org.example.exception.CustomerNotFoundException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Util {

    public static void addCard(Map<String, List<String>> map, String customerId, String card) throws
            CustomerNotFoundException {
        List<String> cards = map.get(customerId);
        if (cards == null) throw new CustomerNotFoundException("Customer " + customerId + " not found!");
        cards.add(card);
    }

    public static Map<String, Integer> detectFraud(Map<String, List<String>> map) {
        Map<String, Integer> count = new HashMap<>();
        for (List<String> cards : map.values()) {
            for (String card : cards) {
                count.put(card, count.getOrDefault(card, 0) + 1);
            }
        }

        Map<String, Integer> duplicates = new TreeMap<>();
        for (Map.Entry<String, Integer> entry : count.entrySet()) {
            if (entry.getValue() > 1) duplicates.put(entry.getKey(), entry.getValue());
        }
        return duplicates;
    }

    public static void printFraudReport(Map<String, Integer> report) {
        if (report.isEmpty()) {
            System.out.println("No duplicates found.");
            return;
        }
        System.out.println("Fraud Report:");
        report.forEach((card, times) -> System.out.println("Card: " + card + ", Duplicated: " + times));
    }
}
