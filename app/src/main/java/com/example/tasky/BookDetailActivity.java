package com.example.tasky;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.tasky.data.local.entity.BookEntity;
import com.example.tasky.data.repository.BookRepository;
import java.io.File;

public class BookDetailActivity extends AppCompatActivity {

    private BookEntity currentBook;
    private BookRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        repository = new BookRepository(getApplication());
        currentBook = (BookEntity) getIntent().getSerializableExtra("EXTRA_BOOK");

        ImageView ivCover = findViewById(R.id.ivDetailCover);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvAuthor = findViewById(R.id.tvDetailAuthor);
        TextView tvStatus = findViewById(R.id.tvDetailStatus);
        Button btnCompleted = findViewById(R.id.btnMarkCompleted);
        Button btnDelete = findViewById(R.id.btnDeleteBook);

        if (currentBook != null) {
            tvTitle.setText(currentBook.getTitle());
            tvAuthor.setText("By: " + currentBook.getAuthor());
            tvStatus.setText("Status: " + currentBook.getStatus() + " | Category: " + currentBook.getCategory());

            if (currentBook.getCoverPath() != null && !currentBook.getCoverPath().isEmpty()) {
                ivCover.setImageURI(Uri.fromFile(new File(currentBook.getCoverPath())));
            }
        }

        btnCompleted.setOnClickListener(v -> {
            if (currentBook != null) {
                repository.updateStatus(currentBook.getId(), "Finished");
                finish();
            }
        });

        btnDelete.setOnClickListener(v -> {
            if (currentBook != null) {
                repository.delete(currentBook);
                finish();
            }
        });
    }
}