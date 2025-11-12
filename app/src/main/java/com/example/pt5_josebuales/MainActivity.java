package com.example.pt5_josebuales;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;
import android.content.SharedPreferences;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private Button btnViewSettings, btnShowPreferences;
    private TextView tvPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnViewSettings = findViewById(R.id.btn_view_settings);
        btnShowPreferences = findViewById(R.id.btn_show_preferences);
        tvPreferences = findViewById(R.id.tv_preferences);

        btnViewSettings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        btnShowPreferences.setOnClickListener(v -> {
            mostrarPreferencias();
        });
    }

    private void mostrarPreferencias() {
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);

        String nombre = prefs.getString("name_surname", "(Sin nombre)");
        String pelicula = prefs.getString("favorite_movie", "(Sin película)");
        String razaFavorita = prefs.getString("favorite_race", "(Sin raza favorita)");
        Set<String> razas = prefs.getStringSet("starwars_races", null);
        boolean notificacion = prefs.getBoolean("notifications", false);

        StringBuilder razasBuilder = new StringBuilder();
        if (razas != null && !razas.isEmpty()) {
            for (String raza : razas) {
                razasBuilder.append(raza).append(", ");
            }
            razasBuilder.setLength(razasBuilder.length() - 2);
        } else {
            razasBuilder.append("(Ninguna seleccionada)");
        }

        String mensaje = "Nombre y apellidos: " + nombre + "\n\n" +
                "Película favorita: " + pelicula + "\n\n" +
                "Razas seleccionadas: " + razasBuilder.toString() + "\n\n" +
                "Notificaciones Star Wars: " + (notificacion ? "Sí" : "No");

        tvPreferences.setText(mensaje);
    }
}