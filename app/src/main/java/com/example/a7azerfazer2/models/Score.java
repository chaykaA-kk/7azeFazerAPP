package com.example.a7azerfazer2.models;

public class Score {
    private int id;
    private int userId;
    private String categorie;
    private int score;
    private int totalQuestions;
    private String date;

    public Score() {
    }

    public Score(int id, int userId, String categorie, int score,
                 int totalQuestions, String date) {
        this.id = id;
        this.userId = userId;
        this.categorie = categorie;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.date = date;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // Méthode utile pour calculer le pourcentage
    public double getPourcentage() {
        if (totalQuestions == 0) return 0;
        return (score * 100.0) / totalQuestions;
    }
}
