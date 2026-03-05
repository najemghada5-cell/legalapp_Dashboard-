package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class LawsActivity extends AppCompatActivity {

    private RecyclerView rvLaws;
    private FloatingActionButton fabAdd;
    private lawAdapter adapter;
    private List<LawModle> lawList;

    private final ActivityResultLauncher<Intent> addLawLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String title = result.getData().getStringExtra("law_title");
                    String content = result.getData().getStringExtra("law_content");

                    if (lawList != null) {
                        lawList.add(0, new LawModle(title, "General Category", content));
                        adapter.notifyItemInserted(0);
                        rvLaws.scrollToPosition(0);
                        Toast.makeText(this, "Law added successfully", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_laws);

        initViews();
        loadLawsData();
        MaterialToolbar toolbar = findViewById(R.id.toolbar_laws);
        toolbar.setNavigationOnClickListener(v -> {
            finish();
        });
    }

    private void initViews() {
        rvLaws = findViewById(R.id.rv_laws);
        fabAdd = findViewById(R.id.fab_add_law);
        rvLaws.setLayoutManager(new LinearLayoutManager(this));

        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(LawsActivity.this, AddLawActivity.class);
            addLawLauncher.launch(intent);
        });
    }

    private void loadLawsData() {
        lawList = new ArrayList<>();
        lawList.add(new LawModle("Penal Code", "Criminal", "Article 1: No crime and no punishment except by law..."));
        lawList.add(new LawModle("Personal Status Law", "Civil", "Article 5: Marriage is a contract between a man and a woman..."));

        adapter = new lawAdapter(lawList, new lawAdapter.OnLawActionListener() {
            @Override
            public void onEdit(LawModle law, int position) {
                Toast.makeText(LawsActivity.this, "Editing: " + law.getTitle(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDelete(LawModle law, int position) {
                if (position != RecyclerView.NO_POSITION) {
                    lawList.remove(position);
                    adapter.notifyItemRemoved(position);
                    adapter.notifyItemRangeChanged(position, lawList.size());
                    Toast.makeText(LawsActivity.this, "Law deleted successfully", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onItemClick(LawModle law) {
                Intent intent = new Intent(LawsActivity.this, LawDetailsActivity.class);
                intent.putExtra("law_title", law.getTitle());
                intent.putExtra("law_content", law.getContent());
                startActivity(intent);
            }
        });


        rvLaws.setAdapter(adapter);
    }
}