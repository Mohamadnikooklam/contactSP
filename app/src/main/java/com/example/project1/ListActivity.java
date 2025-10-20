package com.example.project1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.view.View;

import java.util.ArrayList;

public class ListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<String> names = new ArrayList<>();
    ArrayList<String> ids = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        String first = getIntent().getStringExtra("first");
        String last = getIntent().getStringExtra("last");
        String id = getIntent().getStringExtra("id");

        names.add(first + " " + last);
        ids.add(id);

        recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                View view = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.item_student, parent, false);
                return new RecyclerView.ViewHolder(view) {};
            }

            @Override
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                TextView nameText = holder.itemView.findViewById(R.id.nameText);
                TextView idText = holder.itemView.findViewById(R.id.idText);

                nameText.setText(names.get(position));
                idText.setText("شماره دانشجویی: " + ids.get(position));

                nameText.setOnClickListener(v -> {
                    SharedPreferences prefs = getSharedPreferences("StudentData", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putString("name", names.get(position));
                    editor.putString("id", ids.get(position));
                    editor.apply();
                    Toast.makeText(ListActivity.this, "ذخیره شد ✅", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public int getItemCount() {
                return names.size();
            }
        });
    }
}
