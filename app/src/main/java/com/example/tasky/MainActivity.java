package com.example.tasky;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.tasky.adapter.BookAdapter;
import com.example.tasky.data.local.entity.BookEntity;
import com.example.tasky.data.local.model.Category;
import com.example.tasky.data.repository.BookRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    private BookRepository repository;
    private BookAdapter adapter;
    private boolean isInitialSeedDone = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new BookRepository(getApplication());

        RecyclerView recyclerView = findViewById(R.id.recyclerViewBooks);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new BookAdapter(new ArrayList<>(), (book, position) -> {
            Intent intent = new Intent(MainActivity.this, BookDetailActivity.class);
            intent.putExtra("EXTRA_BOOK", book);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        repository.getAllBooks().observe(this, books -> {
            if (books != null) {
                if (books.isEmpty() && !isInitialSeedDone) {
                    isInitialSeedDone = true;
                    seedInitialData();
                } else {
                    adapter.setBookList(books);
                }
            }
        });

        FloatingActionButton fabAddBook = findViewById(R.id.fabAddBook);
        fabAddBook.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddBookActivity.class);
            startActivity(intent);
        });
    }

    private void seedInitialData() {
        repository.insert(new BookEntity(
                "Clean Code",
                "Robert C. Martin",
                "Reading",
                Category.SCIENCE,
                new Date(),
                null
        ));
        repository.insert(new BookEntity(
                "The Muqaddimah",
                "Ibn Khaldun",
                "Want to Read",
                Category.HISTORY,
                new Date(),
                null
        ));
    }
}