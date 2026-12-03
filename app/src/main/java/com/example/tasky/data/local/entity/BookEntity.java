package com.example.tasky.data.local.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.example.tasky.data.local.model.Category;
import java.io.Serializable;
import java.util.Date;

@Entity(tableName = "books")
public class BookEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "author")
    private String author;

    @ColumnInfo(name = "status")
    private String status;

    @ColumnInfo(name = "category")
    private Category category;

    @ColumnInfo(name = "added_at")
    private Date addedAt;

    @ColumnInfo(name = "cover_path")
    private String coverPath;

    public BookEntity(String title, String author, String status,
                      Category category, Date addedAt, String coverPath) {
        this.title = title;
        this.author = author;
        this.status = status;
        this.category = category;
        this.addedAt = addedAt;
        this.coverPath = coverPath;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Date getAddedAt() { return addedAt; }
    public void setAddedAt(Date addedAt) { this.addedAt = addedAt; }

    public String getCoverPath() { return coverPath; }
    public void setCoverPath(String coverPath) { this.coverPath = coverPath; }
}