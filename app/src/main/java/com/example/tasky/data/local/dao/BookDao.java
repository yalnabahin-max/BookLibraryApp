package com.example.tasky.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.example.tasky.data.local.entity.BookEntity;
import java.util.List;

@Dao
public interface BookDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(BookEntity book);

    @Update
    void update(BookEntity book);

    @Delete
    void delete(BookEntity book);

    @Query("SELECT * FROM books ORDER BY added_at DESC")
    LiveData<List<BookEntity>> getAllBooksLive();

    @Query("SELECT * FROM books WHERE status = :status ORDER BY added_at DESC")
    LiveData<List<BookEntity>> getBooksByStatusLive(String status);

    @Query("UPDATE books SET status = :newStatus WHERE id = :bookId")
    void updateStatus(int bookId, String newStatus);
}