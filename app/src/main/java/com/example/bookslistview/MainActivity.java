package com.example.bookslistview;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerSubjects;
    private Button btnShowBooks;
    private ListView listBooks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the views
        spinnerSubjects = findViewById(R.id.spinnerSubjects);
        btnShowBooks = findViewById(R.id.btnShowBooks);
        listBooks = findViewById(R.id.listBooks);

        // Set up the spinner with subject names
        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                this,
                R.array.subjects,
                android.R.layout.simple_spinner_item
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSubjects.setAdapter(spinnerAdapter);

        // When the user clicks "SHOW BOOKS"
        btnShowBooks.setOnClickListener(v -> {
            String selected = spinnerSubjects.getSelectedItem().toString();
            int booksArrayId;

            // Choose the correct array based on the selected subject
            if (selected.equals("C++")) {
                booksArrayId = R.array.cpp_books;
            } else if (selected.equals("Kotlin")) {
                booksArrayId = R.array.kotlin_books;
            } else {
                booksArrayId = R.array.java_books;
            }

            // Load the selected array of books
            String[] books = getResources().getStringArray(booksArrayId);

            //  Show them in the ListView
            ArrayAdapter<String> booksAdapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    books
            );
            listBooks.setAdapter(booksAdapter);
        });
    }
}