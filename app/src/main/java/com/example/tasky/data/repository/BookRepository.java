package com.example.tasky.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.tasky.data.local.AppDatabase;
import com.example.tasky.data.local.dao.BookDao;
import com.example.tasky.data.local.entity.BookEntity;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BookRepository {

    private final BookDao bookDao;
    private final LiveData<List<BookEntity>> allBooks;
    private final ExecutorService executorService;

    public BookRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        this.bookDao = db.bookDao();
        this.allBooks = bookDao.getAllBooksLive();
        this.executorService = Executors.newFixedThreadPool(2);
    }

    public LiveData<List<BookEntity>> getAllBooks() {
        return allBooks;
    }

    public LiveData<List<BookEntity>> getBooksByStatus(String status) {
        return bookDao.getBooksByStatusLive(status);
    }

    public void insert(BookEntity book) {
        executorService.execute(() -> bookDao.insert(book));
    }

    public void update(BookEntity book) {
        executorService.execute(() -> bookDao.update(book));
    }

    public void updateStatus(int bookId, String newStatus) {
        executorService.execute(() -> bookDao.updateStatus(bookId, newStatus));
    }

    public void delete(BookEntity book) {
        executorService.execute(() -> bookDao.delete(book));
    }
}