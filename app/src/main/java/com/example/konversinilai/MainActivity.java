package com.example.konversinilai;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etNama, etNim, etNilaiTugas, etNilaiUts, etNilaiUas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNama = findViewById(R.id.etNama);
        etNim = findViewById(R.id.etNim);
        etNilaiTugas = findViewById(R.id.etNilaiTugas);
        etNilaiUts = findViewById(R.id.etNilaiUts);
        etNilaiUas = findViewById(R.id.etNilaiUas);
        Button btnHitung = findViewById(R.id.btnHitung);

        btnHitung.setOnClickListener(v -> hitungDanKirimData());
    }

    private void hitungDanKirimData() {
        String nama = etNama.getText().toString().trim();
        String nim = etNim.getText().toString().trim();
        String strTugas = etNilaiTugas.getText().toString().trim();
        String strUts = etNilaiUts.getText().toString().trim();
        String strUas = etNilaiUas.getText().toString().trim();

        // Validasi input
        if (TextUtils.isEmpty(nama) || TextUtils.isEmpty(nim) ||
                TextUtils.isEmpty(strTugas) || TextUtils.isEmpty(strUts) || TextUtils.isEmpty(strUas)) {
            Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
            return;
        }

        double tugas = Double.parseDouble(strTugas);
        double uts = Double.parseDouble(strUts);
        double uas = Double.parseDouble(strUas);

        if (tugas < 0 || tugas > 100 || uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            Toast.makeText(this, "Nilai harus dalam rentang 0 - 100!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 1. Hitung Nilai Akhir (Bobot: Tugas 20%, UTS 30%, UAS 50%)
        double nilaiAkhir = (tugas * 0.20) + (uts * 0.30) + (uas * 0.50);

        // 2. Penentuan Grade menggunakan Kondisi if - else if
        String grade;
        if (nilaiAkhir >= 85) {
            grade = "A";
        } else if (nilaiAkhir >= 75) {
            grade = "B";
        } else if (nilaiAkhir >= 65) {
            grade = "C";
        } else if (nilaiAkhir >= 50) {
            grade = "D";
        } else {
            grade = "E";
        }

        // 3. Penentuan Status Kelulusan menggunakan Kondisi if - else
        String status;
        if (nilaiAkhir >= 65) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }

        // 4. Mengirim data ke HasilActivity menggunakan Explicit Intent
        Intent intent = new Intent(MainActivity.this, HasilActivity.class);
        intent.putExtra("EXTRA_NAMA", nama);
        intent.putExtra("EXTRA_NIM", nim);
        intent.putExtra("EXTRA_TUGAS", tugas);
        intent.putExtra("EXTRA_UTS", uts);
        intent.putExtra("EXTRA_UAS", uas);
        intent.putExtra("EXTRA_NILAI_AKHIR", nilaiAkhir);
        intent.putExtra("EXTRA_GRADE", grade);
        intent.putExtra("EXTRA_STATUS", status);

        startActivity(intent);
    }
}