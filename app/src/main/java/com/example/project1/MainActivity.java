package com.example.project1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText firstNameInput, lastNameInput, studentIdInput;
    Button nextBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firstNameInput = findViewById(R.id.firstNameInput);
        lastNameInput = findViewById(R.id.lastNameInput);
        studentIdInput = findViewById(R.id.studentIdInput);
        nextBtn = findViewById(R.id.nextBtn);

        nextBtn.setOnClickListener(v -> {
            String first = firstNameInput.getText().toString().trim();
            String last = lastNameInput.getText().toString().trim();
            String id = studentIdInput.getText().toString().trim();

            if (!first.isEmpty() && !last.isEmpty() && !id.isEmpty()) {
                Intent intent = new Intent(MainActivity.this, ListActivity.class);
                intent.putExtra("first", first);
                intent.putExtra("last", last);
                intent.putExtra("id", id);
                startActivity(intent);
            }
        });
    }
}
