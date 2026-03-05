package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ConsultationsActivity extends AppCompatActivity {

    private RecyclerView rvConsultations;
    private ConsultationsAdapter adapter;
    private List<ConsultationModel> fullList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consulations);

        initViews();
        loadDummyData();
        setupSearch();
    }

    private void initViews() {
        rvConsultations = findViewById(R.id.rv_consultations);
        EditText etSearch = findViewById(R.id.et_search);
        ImageButton btnExport = findViewById(R.id.btn_export);

        rvConsultations.setLayoutManager(new LinearLayoutManager(this));

        // Export Button Functionality (English)
        btnExport.setOnClickListener(v -> {
            if (fullList.isEmpty()) {
                Toast.makeText(this, "No data available to export", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Exporting " + fullList.size() + " consultations to PDF...", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void loadDummyData() {
        fullList = new ArrayList<>();
        fullList.add(new ConsultationModel("Khaled Walid", "2026-02-28", "I have a consultation regarding land registration."));
        fullList.add(new ConsultationModel("Sarah Mohammed", "2026-03-01", "Inquiry about end-of-service benefits in labor law."));
        fullList.add(new ConsultationModel("Ahmed Ali", "2026-03-02", "How to file a lawsuit to collect a bank check?"));

        adapter = new ConsultationsAdapter(new ArrayList<>(fullList));
        rvConsultations.setAdapter(adapter);
    }

    private void setupSearch() {
        EditText etSearch = findViewById(R.id.et_search);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        List<ConsultationModel> filteredList = new ArrayList<>();

        for (ConsultationModel item : fullList) {
            if (item.name.toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }

        adapter.filterList(filteredList);
    }
}