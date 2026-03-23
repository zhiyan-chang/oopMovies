package com.example.oopmovies;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class MovieViewHolder extends RecyclerView.ViewHolder {

    ImageView posterImageView;
    TextView titleTextView;
    TextView yearTextView;
    TextView genreTextView;

    public MovieViewHolder(View itemView) {
        super(itemView);
        posterImageView = itemView.findViewById(R.id.posterImageView);
        titleTextView = itemView.findViewById(R.id.titleTextView);
        yearTextView = itemView.findViewById(R.id.yearTextView);
        genreTextView = itemView.findViewById(R.id.genreTextView);
    }

    public void bind(Movie movie) {
        titleTextView.setText(movie.getTitle());
        yearTextView.setText("Year: " + movie.getYear());
        genreTextView.setText("Genre: " + movie.getGenre());

        posterImageView.setImageResource(R.mipmap.ic_launcher);
    }
}