package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private TextView txtAdminName, txtUserCount, txtLawCount;
    private MaterialButton btnManageLaws, btnManageCats, btnMessages, btnAllLaws, btnAllCats, btnConsultations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupDashboardData();
        setupClickListeners();
    }

    private void initViews() {
        txtAdminName = findViewById(R.id.txt_admin_name);
        txtUserCount = findViewById(R.id.count_users);
        txtLawCount = findViewById(R.id.count_laws);

        btnManageLaws = findViewById(R.id.btn_manage_laws);
        btnManageCats = findViewById(R.id.btn_manage_cats);

        btnMessages = findViewById(R.id.btn_messages);
        btnAllLaws = findViewById(R.id.btn_all_laws);
        btnAllCats = findViewById(R.id.btn_all_cats);
        btnConsultations = findViewById(R.id.btn_consultations);
    }

    private void setupDashboardData() {
        txtAdminName.setText("Welcome back, Admin 👋");
        txtUserCount.setText("25");
        txtLawCount.setText("142");
    }

    private void setupClickListeners() {
        btnManageLaws.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, LawsActivity.class)));

        btnManageCats.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CategoriesActivity.class)));

        btnAllLaws.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AllLawsViewActivity.class)));

        btnAllCats.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AllCategoriesActivity.class)));

        btnConsultations.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ConsultationsActivity.class)));

        btnMessages.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MessagesActivity.class)));
    }

}