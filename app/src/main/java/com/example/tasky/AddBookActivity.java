package com.example.tasky;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.example.tasky.data.local.entity.BookEntity;
import com.example.tasky.data.local.model.Category;
import com.example.tasky.data.repository.BookRepository;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;

public class AddBookActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private ImageView ivPreviewCover;
    private EditText etTitle, etAuthor, etCategory, etStatus;
    private BookRepository repository;
    private String savedCoverPath = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        repository = new BookRepository(getApplication());

        ivPreviewCover = findViewById(R.id.ivPreviewCover);
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etCategory = findViewById(R.id.etCategory);
        etStatus = findViewById(R.id.etStatus);
        Button btnPickImage = findViewById(R.id.btnPickImage);
        Button btnSaveBook = findViewById(R.id.btnSaveBook);

        btnPickImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });

        btnSaveBook.setOnClickListener(v -> saveBook());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri uri = data.getData();
            ivPreviewCover.setImageURI(uri);
            savedCoverPath = copyUriToInternalStorage(uri);
        }
    }

    private void saveBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String catInput = etCategory.getText().toString().trim().toUpperCase();
        String status = etStatus.getText().toString().trim();

        if (TextUtils.isEmpty(title)) {
            etTitle.setError("Please enter book title");
            return;
        }
        if (TextUtils.isEmpty(author)) {
            etAuthor.setError("Please enter author name");
            return;
        }
        if (TextUtils.isEmpty(status)) {
            status = "Reading";
        }

        Category selectedCategory;
        try {
            selectedCategory = Category.valueOf(catInput);
        } catch (Exception e) {
            selectedCategory = Category.OTHER;
        }

        BookEntity newBook = new BookEntity(
                title,
                author,
                status,
                selectedCategory,
                new Date(),
                savedCoverPath
        );

        repository.insert(newBook);
        Toast.makeText(this, "Book saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private String copyUriToInternalStorage(Uri uri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) return null;

            File coversDir = new File(getFilesDir(), "book_covers");
            if (!coversDir.exists()) {
                coversDir.mkdirs();
            }

            File destFile = new File(coversDir, "cover_" + System.currentTimeMillis() + ".jpg");
            OutputStream outputStream = new FileOutputStream(destFile);

            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.close();
            inputStream.close();
            return destFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}