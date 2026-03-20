package service;

import model.habit;
import java.util.*;
public class habitservice {
    private Map<String, List<habit>> habitMap = new HashMap<>();
    public void addHabit(String username, String name, String freq) {
        habitMap.putIfAbsent(username, new ArrayList<>());
        habitMap.get(username).add(new habit(name, freq));
        System.out.println("habit added!");
    }
    public void viewHabits(String username) {
        List<habit> list = habitMap.get(username);

        if (list == null || list.isEmpty()) {
            System.out.println("No Habits found.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    public void markComplete(String username, int index) {
        List<habit> list = habitMap.get(username);

        if (list != null && index >= 0 && index < list.size()) {
            list.get(index).markCompleted();
            System.out.println("Marked as completed!");
        } else {
            System.out.println("Invalid habit number!");
        }
    }

    public void showAnalytics(String username) {
        List<habit> list = habitMap.get(username);
        if (list == null || list.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        System.out.println("\nHabit Analytics:");
        for (habit h : list) {
            System.out.println(h);
        }
        int points = getTotalPoints(username);
        System.out.println("\nTotal Points: " + points);
        if (points >= 100)
            System.out.println(" Level: PRO");
        else if (points >= 50)
            System.out.println("Level: INTERMEDIATE");
        else
            System.out.println("Level: BEGINNER");
    }
    public int getTotalPoints(String username) {
        List<habit> list = habitMap.get(username);
        int total = 0;
        if (list != null) {
            for (habit h : list) {
                total += h.getPoints();
            }
        }
        return total;
    }
}