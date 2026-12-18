package io.github.ryttdev.dapdapmalaysianfooddiscoverapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        String nama = getIntent().getStringExtra("nama");
        if (nama == null || nama.isEmpty()) {
            nama = getIntent().getStringExtra("NAMA_PENGGUNA");
        }
        if (nama == null || nama.isEmpty()) {
            nama = "Harith";
        }

        TextView tv = findViewById(R.id.tvSelamat);
        tv.setText("Selamat datang, " + nama + "!");

        findViewById(R.id.btnKeluar).setOnClickListener(v ->
            new AlertDialog.Builder(this)
                .setTitle("Log Keluar")
                .setMessage("Anda pasti mahu log keluar?")
                .setPositiveButton("Ya", (d, w) -> finish())
                .setNegativeButton("Batal", null)
                .show());
    }
}
