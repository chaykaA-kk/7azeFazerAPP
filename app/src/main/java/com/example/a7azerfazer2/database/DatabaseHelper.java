package com.example.a7azerfazer2.database;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.a7azerfazer2.models.Question;
import com.example.a7azerfazer2.models.Score;
import com.example.a7azerfazer2.models.User;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "AzerFazer.db";
    private static final int DATABASE_VERSION = 1;

    // Table Users
    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "id";
    private static final String COL_USER_NOM = "nom";
    private static final String COL_USER_PRENOM = "prenom";
    private static final String COL_USER_EMAIL = "email";
    private static final String COL_USER_PASSWORD = "password";

    // Table Questions
    private static final String TABLE_QUESTIONS = "questions";
    private static final String COL_QUESTION_ID = "id";
    private static final String COL_QUESTION_CATEGORIE = "categorie";
    private static final String COL_QUESTION_TEXT = "question";
    private static final String COL_QUESTION_OPT1 = "option1";
    private static final String COL_QUESTION_OPT2 = "option2";
    private static final String COL_QUESTION_OPT3 = "option3";
    private static final String COL_QUESTION_OPT4 = "option4";
    private static final String COL_QUESTION_ANSWER = "bonne_reponse";

    // Table Scores
    private static final String TABLE_SCORES = "scores";
    private static final String COL_SCORE_ID = "id";
    private static final String COL_SCORE_USER_ID = "user_id";
    private static final String COL_SCORE_CATEGORIE = "categorie";
    private static final String COL_SCORE_SCORE = "score";
    private static final String COL_SCORE_TOTAL = "total_questions";
    private static final String COL_SCORE_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Créer table Users
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NOM + " TEXT, " +
                COL_USER_PRENOM + " TEXT, " +
                COL_USER_EMAIL + " TEXT UNIQUE, " +
                COL_USER_PASSWORD + " TEXT)";
        db.execSQL(createUsersTable);

        // Créer table Questions
        String createQuestionsTable = "CREATE TABLE " + TABLE_QUESTIONS + " (" +
                COL_QUESTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_QUESTION_CATEGORIE + " TEXT, " +
                COL_QUESTION_TEXT + " TEXT, " +
                COL_QUESTION_OPT1 + " TEXT, " +
                COL_QUESTION_OPT2 + " TEXT, " +
                COL_QUESTION_OPT3 + " TEXT, " +
                COL_QUESTION_OPT4 + " TEXT, " +
                COL_QUESTION_ANSWER + " INTEGER)";
        db.execSQL(createQuestionsTable);

        // Créer table Scores
        String createScoresTable = "CREATE TABLE " + TABLE_SCORES + " (" +
                COL_SCORE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_SCORE_USER_ID + " INTEGER, " +
                COL_SCORE_CATEGORIE + " TEXT, " +
                COL_SCORE_SCORE + " INTEGER, " +
                COL_SCORE_TOTAL + " INTEGER, " +
                COL_SCORE_DATE + " TEXT, " +
                "FOREIGN KEY(" + COL_SCORE_USER_ID + ") REFERENCES " +
                TABLE_USERS + "(" + COL_USER_ID + "))";
        db.execSQL(createScoresTable);

        // Insérer des questions exemples
        insertSampleQuestions(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCORES);
        onCreate(db);
    }

    // ==================== MÉTHODES USERS ====================

    // Inscription
    public boolean registerUser(String nom, String prenom, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NOM, nom);
        values.put(COL_USER_PRENOM, prenom);
        values.put(COL_USER_EMAIL, email);
        values.put(COL_USER_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // Connexion
    public User loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                null,
                COL_USER_EMAIL + "=? AND " + COL_USER_PASSWORD + "=?",
                new String[]{email, password},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            User user = new User();
            user.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_USER_ID)));
            user.setNom(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_NOM)));
            user.setPrenom(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_PRENOM)));
            user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_EMAIL)));
            user.setMotDePasse(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_PASSWORD)));
            cursor.close();
            return user;
        }
        if (cursor != null) cursor.close();
        return null;
    }

    // Vérifier si email existe
    public boolean isEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COL_USER_ID},
                COL_USER_EMAIL + "=?",
                new String[]{email},
                null, null, null);

        boolean exists = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return exists;
    }

    // ==================== MÉTHODES QUESTIONS ====================

    // Insérer des questions exemples
    private void insertSampleQuestions(SQLiteDatabase db) {
        // Questions Informatique
        insertQuestion(db, "Informatique", "Que signifie HTML ?",
                "HyperText Markup Language", "High Tech Modern Language",
                "Home Tool Markup Language", "Hyperlink Text Markup Language", 1);

        insertQuestion(db, "Informatique", "Quel langage est utilisé pour Android ?",
                "Java", "Python", "C++", "Ruby", 1);

        insertQuestion(db, "Informatique", "Quelle est la base de données utilisée dans ce projet ?",
                "SQLite", "MySQL", "MongoDB", "PostgreSQL", 1);

        insertQuestion(db, "Informatique", "Qu'est-ce qu'une Activity dans Android ?",
                "Un écran de l'application", "Une base de données",
                "Un fichier XML", "Un service", 1);

        insertQuestion(db, "Informatique", "Que signifie API ?",
                "Application Programming Interface", "Advanced Programming Interface",
                "Application Process Integration", "Advanced Process Interface", 1);

        // Questions Culture Générale
        insertQuestion(db, "Culture Générale", "Quelle est la capitale de la France ?",
                "Paris", "Londres", "Berlin", "Madrid", 1);

        insertQuestion(db, "Culture Générale", "Combien de continents y a-t-il ?",
                "7", "5", "6", "8", 1);

        insertQuestion(db, "Culture Générale", "Quel est le plus grand océan ?",
                "Pacifique", "Atlantique", "Indien", "Arctique", 1);

        insertQuestion(db, "Culture Générale", "En quelle année l'homme a-t-il marché sur la Lune ?",
                "1969", "1965", "1972", "1960", 1);

        insertQuestion(db, "Culture Générale", "Qui a peint la Joconde ?",
                "Léonard de Vinci", "Michel-Ange", "Picasso", "Van Gogh", 1);

        // Questions Cinéma
        insertQuestion(db, "Cinéma", "Qui a réalisé 'Titanic' ?",
                "James Cameron", "Steven Spielberg", "Christopher Nolan", "Martin Scorsese", 1);

        insertQuestion(db, "Cinéma", "Quel film a gagné l'Oscar du meilleur film en 2020 ?",
                "Parasite", "1917", "Joker", "Once Upon a Time in Hollywood", 1);

        insertQuestion(db, "Cinéma", "Dans 'Star Wars', qui est le père de Luke Skywalker ?",
                "Darth Vader", "Obi-Wan Kenobi", "Yoda", "Han Solo", 1);

        insertQuestion(db, "Cinéma", "Quel acteur joue Iron Man dans l'univers Marvel ?",
                "Robert Downey Jr.", "Chris Evans", "Chris Hemsworth", "Mark Ruffalo", 1);

        insertQuestion(db, "Cinéma", "Quel est le premier film d'animation de Disney ?",
                "Blanche-Neige", "Pinocchio", "Fantasia", "Dumbo", 1);
    }

    private void insertQuestion(SQLiteDatabase db, String categorie, String question,
                                String opt1, String opt2, String opt3, String opt4, int answer) {
        ContentValues values = new ContentValues();
        values.put(COL_QUESTION_CATEGORIE, categorie);
        values.put(COL_QUESTION_TEXT, question);
        values.put(COL_QUESTION_OPT1, opt1);
        values.put(COL_QUESTION_OPT2, opt2);
        values.put(COL_QUESTION_OPT3, opt3);
        values.put(COL_QUESTION_OPT4, opt4);
        values.put(COL_QUESTION_ANSWER, answer);
        db.insert(TABLE_QUESTIONS, null, values);
    }

    // Récupérer les questions par catégorie
    public List<Question> getQuestionsByCategorie(String categorie) {
        List<Question> questions = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_QUESTIONS,
                null,
                COL_QUESTION_CATEGORIE + "=?",
                new String[]{categorie},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Question q = new Question();
                q.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUESTION_ID)));
                q.setCategorie(cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_CATEGORIE)));
                q.setQuestion(cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_TEXT)));
                q.setOption1(cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_OPT1)));
                q.setOption2(cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_OPT2)));
                q.setOption3(cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_OPT3)));
                q.setOption4(cursor.getString(cursor.getColumnIndexOrThrow(COL_QUESTION_OPT4)));
                q.setBonneReponse(cursor.getInt(cursor.getColumnIndexOrThrow(COL_QUESTION_ANSWER)));
                questions.add(q);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return questions;
    }

    // ==================== MÉTHODES SCORES ====================

    // Enregistrer un score
    public boolean saveScore(int userId, String categorie, int score, int totalQuestions) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        String currentDate = new SimpleDateFormat("dd/MM/yyyy HH:mm",
                Locale.getDefault()).format(new Date());

        values.put(COL_SCORE_USER_ID, userId);
        values.put(COL_SCORE_CATEGORIE, categorie);
        values.put(COL_SCORE_SCORE, score);
        values.put(COL_SCORE_TOTAL, totalQuestions);
        values.put(COL_SCORE_DATE, currentDate);

        long result = db.insert(TABLE_SCORES, null, values);
        return result != -1;
    }

    // Récupérer l'historique d'un utilisateur
    public List<Score> getScoresByUser(int userId) {
        List<Score> scores = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_SCORES,
                null,
                COL_SCORE_USER_ID + "=?",
                new String[]{String.valueOf(userId)},
                null, null,
                COL_SCORE_ID + " DESC"); // Ordre décroissant (plus récent en premier)

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Score s = new Score();
                s.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_SCORE_ID)));
                s.setUserId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_SCORE_USER_ID)));
                s.setCategorie(cursor.getString(cursor.getColumnIndexOrThrow(COL_SCORE_CATEGORIE)));
                s.setScore(cursor.getInt(cursor.getColumnIndexOrThrow(COL_SCORE_SCORE)));
                s.setTotalQuestions(cursor.getInt(cursor.getColumnIndexOrThrow(COL_SCORE_TOTAL)));
                s.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COL_SCORE_DATE)));
                scores.add(s);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return scores;
    }
}