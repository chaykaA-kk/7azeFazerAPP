package com.example.a7azerfazer2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

public class MenuActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private CardView cardInformatique, cardCultureGenerale, cardCinema;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
/*
        // Initialisation
        sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("7azer Fazer");

        // Vues
        tvWelcome = findViewById(R.id.tvWelcome);
        cardInformatique = findViewById(R.id.cardInformatique);
        cardCultureGenerale = findViewById(R.id.cardCultureGenerale);
        cardCinema = findViewById(R.id.cardCinema);

        // Afficher le nom de l'utilisateur
        String userName = sharedPreferences.getString("userName", "Utilisateur");
        tvWelcome.setText("Bienvenue, " + userName + " !");

        // Clics sur les catégories
        cardInformatique.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz("Informatique");
            }
        });

        cardCultureGenerale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz("Culture Générale");
            }
        });

        cardCinema.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startQuiz("Cinéma");
            }
        });
    }

    private void startQuiz(String categorie) {
        Intent intent = new Intent(MenuActivity.this, QuizActivity.class);
        intent.putExtra("CATEGORIE", categorie);
        startActivity(intent);
    }

    // Menu (options dans la toolbar)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_historique) {
            // Aller vers l'historique
            Intent intent = new Intent(MenuActivity.this, HistoriqueActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_deconnexion) {
            // Déconnexion
            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void logout() {
        // Supprimer la session
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        Toast.makeText(this, "Déconnexion réussie", Toast.LENGTH_SHORT).show();

        // Retour au login
        Intent intent = new Intent(MenuActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();*/
    }
}