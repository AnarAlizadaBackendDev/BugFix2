package org.example.model;

public class Student {
    private String name;
    private int mathScore;
    private int scienceScore;
    private int englishScore;

    public Student(String name, int mathScore, int scienceScore, int englishScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.scienceScore = englishScore;
        this.englishScore = englishScore;
    }

    public String getName() {
        return name;
    }

    public int getMathScore() {
        return mathScore;
    }

    public int getScienceScore() {
        return scienceScore;
    }

    public int getEnglishScore() {
        return englishScore;
    }
}
