package service;

import model.Journal;
import java.util.*;

public class journalservice {

    private Map<String, List<Journal>> journalMap = new HashMap<>();

    public void addEntry(String username, String note, String mood) {
        journalMap.putIfAbsent(username, new ArrayList<>());
        journalMap.get(username).add(new Journal(note, mood));

        System.out.println("Journal entry added!");
    }
    public void viewEntries(String username) {
        List<Journal> list = journalMap.get(username);

        if (list == null || list.isEmpty()) {
            System.out.println("No journal entries found.");
            return;
        }
        System.out.println("\n Your Journal:");
        for (Journal j : list) {
            System.out.println(j);
        }
    }
}