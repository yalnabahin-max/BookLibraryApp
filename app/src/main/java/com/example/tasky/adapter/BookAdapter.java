package com.example.tasky.adapter;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.tasky.R;
import com.example.tasky.data.local.entity.BookEntity;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(BookEntity book, int position);
    }

    private List<BookEntity> bookList;
    private final OnItemClickListener listener;
    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

    public BookAdapter(List<BookEntity> bookList, OnItemClickListener listener) {
        this.bookList = bookList;
        this.listener = listener;
    }

    public void setBookList(List<BookEntity> newList) {
        this.bookList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        BookEntity book = bookList.get(position);

        holder.tvTitle.setText(book.getTitle());
        holder.tvAuthor.setText(book.getAuthor());

        String dateStr = book.getAddedAt() != null ? dateFormat.format(book.getAddedAt()) : "";
        holder.tvMeta.setText(book.getStatus() + " • " + book.getCategory() + " • " + dateStr);

        if (book.getCoverPath() != null && !book.getCoverPath().isEmpty()) {
            if (book.getCoverPath().startsWith("content://")) {
                holder.ivCover.setImageURI(Uri.parse(book.getCoverPath()));
            } else {
                holder.ivCover.setImageURI(Uri.fromFile(new File(book.getCoverPath())));
            }
        } else {
            holder.ivCover.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(book, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookList == null ? 0 : bookList.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCover;
        TextView tvTitle, tvAuthor, tvMeta;

        BookViewHolder(View itemView) {
            super(itemView);
            ivCover = itemView.findViewById(R.id.ivCover);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            tvMeta = itemView.findViewById(R.id.tvMeta);
        }
    }
}