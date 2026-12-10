package com.example.konversinilai;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class HasilActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hasil);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvNama = findViewById(R.id.tvNama);
        TextView tvNim = findViewById(R.id.tvNim);
        TextView tvTugas = findViewById(R.id.tvTugas);
        TextView tvUts = findViewById(R.id.tvUts);
        TextView tvUas = findViewById(R.id.tvUas);
        TextView tvNilaiAkhir = findViewById(R.id.tvNilaiAkhir);
        TextView tvGrade = findViewById(R.id.tvGrade);
        TextView tvStatus = findViewById(R.id.tvStatus);
        Button btnKembali = findViewById(R.id.btnKembali);

        Intent intent = getIntent();
        if (intent != null) {
            String nama = intent.getStringExtra("EXTRA_NAMA");
            String nim = intent.getStringExtra("EXTRA_NIM");
            double tugas = intent.getDoubleExtra("EXTRA_TUGAS", 0.0);
            double uts = intent.getDoubleExtra("EXTRA_UTS", 0.0);
            double uas = intent.getDoubleExtra("EXTRA_UAS", 0.0);
            double nilaiAkhir = intent.getDoubleExtra("EXTRA_NILAI_AKHIR", 0.0);
            String grade = intent.getStringExtra("EXTRA_GRADE");
            String status = intent.getStringExtra("EXTRA_STATUS");

            tvNama.setText("Nama: " + (nama != null ? nama : "-"));
            tvNim.setText("NIM: " + (nim != null ? nim : "-"));
            tvTugas.setText(String.format(Locale.getDefault(), "Nilai Tugas: %.2f", tugas));
            tvUts.setText(String.format(Locale.getDefault(), "Nilai UTS: %.2f", uts));
            tvUas.setText(String.format(Locale.getDefault(), "Nilai UAS: %.2f", uas));
            tvNilaiAkhir.setText(String.format(Locale.getDefault(), "Nilai Akhir: %.2f", nilaiAkhir));
            tvGrade.setText("Grade: " + (grade != null ? grade : "-"));
            tvStatus.setText("Status: " + (status != null ? status : "-"));

            if ("LULUS".equals(status)) {
                tvStatus.setTextColor(ContextCompat.getColor(this, R.color.lulus));
            } else {
                tvStatus.setTextColor(ContextCompat.getColor(this, R.color.gagal));
            }
        }

        btnKembali.setOnClickListener(v -> finish());
    }
}