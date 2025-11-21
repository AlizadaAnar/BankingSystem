package org.example.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.example.util.Util.addCard;
import static org.example.util.Util.detectFraud;
import static org.example.util.Util.printFraudReport;

public class BankFraudDetectionSimple {
    public static void main(String[] args) throws Exception {

        Map<String, List<String>> customerCards = new HashMap<>();

        // 1. Add 5 customers with 2-4 cards each
        customerCards.put("CUST1", new ArrayList<>(Arrays.asList("1111", "2222")));
        customerCards.put("CUST2", new ArrayList<>(Arrays.asList("3333", "4444")));
        customerCards.put("CUST3", new ArrayList<>(Arrays.asList("5555", "2222"))); // duplicate 2222
        customerCards.put("CUST4", new ArrayList<>(Arrays.asList("6666", "7777")));
        customerCards.put("CUST5", new ArrayList<>(Arrays.asList("1111", "8888"))); // duplicate 1111

        // 2. Add new card for a customer
        addCard(customerCards, "CUST2", "9999");

        // 3. Detect duplicates
        Map<String, Integer> fraudReport = detectFraud(customerCards);

        // 4. Print fraud report
        printFraudReport(fraudReport);
    }
}
