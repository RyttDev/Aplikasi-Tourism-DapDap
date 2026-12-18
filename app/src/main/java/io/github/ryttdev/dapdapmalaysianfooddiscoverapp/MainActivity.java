package io.github.ryttdev.dapdapmalaysianfooddiscoverapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    DBHelper db;
    EditText etNama, etKata;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);
        etNama = findViewById(R.id.etNama);
        etKata = findViewById(R.id.etKata);

        findViewById(R.id.btnLogin).setOnClickListener(v -> logMasuk());
        findViewById(R.id.btnDaftar).setOnClickListener(v -> daftar());
    }

    private void logMasuk() {
        String nama = etNama.getText().toString().trim();
        String kata = etKata.getText().toString();
        if (nama.isEmpty() || kata.isEmpty()) {
            Toast.makeText(this, "Sila isi semua medan", Toast.LENGTH_SHORT).show();
            return;
        }
        if (db.semakLogin(nama, kata)) {
            Toast.makeText(this, "Log masuk berjaya", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(MainActivity.this, MenuActivity.class);
            i.putExtra("nama", nama);
            startActivity(i);
        } else {
            Toast.makeText(this, "Nama pengguna atau kata laluan salah", Toast.LENGTH_SHORT).show();
        }
    }

    private void daftar() {
        String nama = etNama.getText().toString().trim();
        String kata = etKata.getText().toString();
        if (nama.isEmpty() || kata.length() < 4) {
            Toast.makeText(this, "Isi nama dan kata laluan (min 4 aksara)", Toast.LENGTH_SHORT).show();
            return;
        }
        if (db.daftar(nama, kata)) {
            Toast.makeText(this, "Pendaftaran berjaya. Sila log masuk.", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Nama pengguna sudah wujud", Toast.LENGTH_SHORT).show();
        }
    }
}
