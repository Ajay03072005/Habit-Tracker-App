package model;

public class habit {
    private String name;
    private String frequency;
    private boolean completed;
    private int streak;
    private int totalDays;
    private int completedDays;
    public habit(String name, String frequency) {
        this.name = name;
        this.frequency = frequency;
        this.completed = false;
        this.streak = 0;
        this.totalDays = 0;
        this.completedDays = 0;
    }
    private int points;

    public void markCompleted() {
        completed = true;
        streak++;
        completedDays++;
        totalDays++;
        points += 10;
    }
    public int getPoints() {
        return points;
    }

    public void markMissed() {
        completed = false;
        streak = 0;
        totalDays++;
    }

    public int getStreak() {
        return streak;
    }
    public double getProgress() {
        if (totalDays == 0) return 0;
        return (completedDays * 100.0) / totalDays;
    }
    public String toString() {
        return name + " | " + frequency +
                " | Streak: " + streak +
                " | Progress: " + String.format("%.2f", getProgress()) + "%" +
                " | " + (completed ? "Done" : "Pending");
    }
}