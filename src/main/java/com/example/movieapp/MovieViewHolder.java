package com.example.movieapp;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MovieViewHolder extends RecyclerView.ViewHolder {

    TextView title, year, genre;

    public MovieViewHolder(@NonNull View itemView) {
        super(itemView);

        title = itemView.findViewById(R.id.titleTextView);
        year = itemView.findViewById(R.id.yearTextView);
        genre = itemView.findViewById(R.id.genreTextView);
    }

    public void bind(Movie movie) {
        title.setText(movie.getTitle());

        if (movie.getYear() == 0) {
            year.setText("Year: Unknown");
        } else {
            year.setText("Year: " + movie.getYear());
        }

        genre.setText("Genre: " + movie.getGenre());
    }
}