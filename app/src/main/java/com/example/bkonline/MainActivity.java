package com.example.bkonline;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etName, etIdNumber, etConsultation;
    private TextInputEditText etReasonPribadi, etReasonSosial;
    private TextInputEditText etScheduleDate, etScheduleTime;
    private Button btnSubmit, btnReset, btnDone;
    private Button btnApplyPribadi, btnApplySosial;
    private CardView cardRegistration, cardSummary;
    private LinearLayout layoutServices;
    private TextView tvSummaryDetails, tvSelectedJadwal;

    // Variabel Penampung Data
    private String namaUser, idUser, keluhanAwal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi View Registrasi
        etName = findViewById(R.id.etName);
        etIdNumber = findViewById(R.id.etIdNumber);
        etConsultation = findViewById(R.id.etConsultation);
        btnSubmit = findViewById(R.id.btnSubmit);
        cardRegistration = findViewById(R.id.cardRegistration);

        // Inisialisasi View Layanan & Jadwal
        layoutServices = findViewById(R.id.layoutServices);
        etScheduleDate = findViewById(R.id.etScheduleDate);
        etScheduleTime = findViewById(R.id.etScheduleTime);
        etReasonPribadi = findViewById(R.id.etReasonPribadi);
        etReasonSosial = findViewById(R.id.etReasonSosial);
        btnApplyPribadi = findViewById(R.id.btnApplyPribadi);
        btnApplySosial = findViewById(R.id.btnApplySosial);
        btnReset = findViewById(R.id.btnReset);

        // Inisialisasi View Rekap
        cardSummary = findViewById(R.id.cardSummary);
        tvSummaryDetails = findViewById(R.id.tvSummaryDetails);
        tvSelectedJadwal = findViewById(R.id.tvSelectedJadwal);
        btnDone = findViewById(R.id.btnDone);

        // Dialog Pemilihan Tanggal
        etScheduleDate.setOnClickListener(v -> showDatePicker());

        // Dialog Pemilihan Jam
        etScheduleTime.setOnClickListener(v -> showTimePicker());

        // 1. Tombol Registrasi
        btnSubmit.setOnClickListener(v -> prosesPendaftaran());

        // 2. Tombol Ajukan (Pribadi)
        btnApplyPribadi.setOnClickListener(v -> tampilkanRekap("Konseling Pribadi", etReasonPribadi.getText().toString()));

        // 3. Tombol Ajukan (Sosial)
        btnApplySosial.setOnClickListener(v -> tampilkanRekap("Konseling Sosial", etReasonSosial.getText().toString()));

        // 4. Tombol Kembali
        btnReset.setOnClickListener(v -> resetSemua());

        // 5. Tombol Selesai
        btnDone.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Data Berhasil Disimpan!", Toast.LENGTH_SHORT).show();
            resetSemua();
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> 
                        etScheduleDate.setText(String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, monthOfYear + 1, year1)), 
                year, month, day);
        datePickerDialog.show();
    }

    private void showTimePicker() {
        final Calendar c = Calendar.getInstance();
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute1) -> 
                        etScheduleTime.setText(String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute1)), 
                hour, minute, true);
        timePickerDialog.show();
    }

    private void prosesPendaftaran() {
        namaUser = etName.getText().toString().trim();
        idUser = etIdNumber.getText().toString().trim();
        keluhanAwal = etConsultation.getText().toString().trim();

        if (namaUser.isEmpty() || idUser.isEmpty()) {
            Toast.makeText(this, "Nama dan ID tidak boleh kosong", Toast.LENGTH_SHORT).show();
            return;
        }

        cardRegistration.setVisibility(View.GONE);
        layoutServices.setVisibility(View.VISIBLE);
    }

    private void tampilkanRekap(String jenisLayanan, String alasan) {
        String tgl = etScheduleDate.getText().toString();
        String jam = etScheduleTime.getText().toString();

        if (tgl.isEmpty() || jam.isEmpty()) {
            Toast.makeText(this, "Mohon tentukan jadwal terlebih dahulu", Toast.LENGTH_SHORT).show();
            return;
        }

        if (alasan.trim().isEmpty()) {
            Toast.makeText(this, "Mohon isi alasan terlebih dahulu", Toast.LENGTH_SHORT).show();
            return;
        }

        // Susun Rekapitulasi
        String rekap = "NAMA: " + namaUser + "\n" +
                       "ID/KELAS: " + idUser + "\n" +
                       "LAYANAN: " + jenisLayanan + "\n" +
                       "ALASAN: " + alasan + "\n" +
                       "KELUHAN AWAL: " + keluhanAwal;

        tvSummaryDetails.setText(rekap);
        tvSelectedJadwal.setText("Tanggal: " + tgl + "\nJam: " + jam);

        // Sembunyikan menu layanan, tampilkan rekap & jadwal
        layoutServices.setVisibility(View.GONE);
        cardSummary.setVisibility(View.VISIBLE);
    }

    private void resetSemua() {
        etName.setText("");
        etIdNumber.setText("");
        etConsultation.setText("");
        etReasonPribadi.setText("");
        etReasonSosial.setText("");
        etScheduleDate.setText("");
        etScheduleTime.setText("");
        
        cardRegistration.setVisibility(View.VISIBLE);
        layoutServices.setVisibility(View.GONE);
        cardSummary.setVisibility(View.GONE);
    }
}
