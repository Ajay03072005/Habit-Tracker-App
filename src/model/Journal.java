package model;

import java.time.LocalDate;

public class Journal {
    private LocalDate date;
    private String note;
    private String mood;
    public Journal(String note, String mood) {
        this.date = LocalDate.now();
        this.note = note;
        this.mood = mood;
    }
    public LocalDate getDate() {
        return date;
    }
    public String toString() {
        return date + " | Mood: " + mood + " | Note: " + note;
    }
}