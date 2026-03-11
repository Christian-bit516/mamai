package com.example.tarea;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Enlace con el botón de la interfaz
        Button btn = findViewById(R.id.btnping);
        if (btn != null) {
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkConnection();
                }
            });
        }
    }

    // Método para verificar la conexión a la red (Actualizado para APIs modernas)
    protected boolean isConnected() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return false;

        Network network = cm.getActiveNetwork();
        if (network == null) return false;

        NetworkCapabilities capabilities = cm.getNetworkCapabilities(network);
        return capabilities != null && (
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET));
    }

    // Método que evalúa la conexión y lanza el Toast o la siguiente Actividad
    private void checkConnection() {
        if (isConnected()) {
            Toast.makeText(this, "¡Estamos conectados!", Toast.LENGTH_SHORT).show();
            try {
                Intent intent = new Intent(this, MapsActivity.class);
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "Error: No se encontró la actividad del mapa", Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(this, "No hay conexión a internet", Toast.LENGTH_SHORT).show();
        }
    }
}