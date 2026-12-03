package com.example.moviefinder.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.Glide;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import com.example.moviefinder.R;
import com.example.moviefinder.databinding.ItemMovieBinding;
import com.example.moviefinder.model.Movie;

public class MovieAdapter
        extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    public interface OnMovieClickListener {
        void onMovieClick(Movie movie);
    }

    private final List<Movie> movies = new ArrayList<>();
    private final OnMovieClickListener listener;
    private final OnRemoveFavoriteListener removeListener;

    public MovieAdapter(OnMovieClickListener listener) {
        this(listener, null);
    }

    public MovieAdapter(OnMovieClickListener listener,
                        OnRemoveFavoriteListener removeListener) {
        this.listener = listener;
        this.removeListener = removeListener;
    }
    public interface OnRemoveFavoriteListener {
        void onRemoveFavorite(Movie movie);
    }
    public void setMovies(List<Movie> newMovies) {
        movies.clear();
        movies.addAll(newMovies);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        ItemMovieBinding b = ItemMovieBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);

        return new MovieViewHolder(b);
    }

    @Override
    public void onBindViewHolder(
            @NonNull MovieViewHolder holder, int position) {
        holder.bind(movies.get(position));
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    class MovieViewHolder extends RecyclerView.ViewHolder {

        private final ItemMovieBinding b;

        MovieViewHolder(ItemMovieBinding b) {
            super(b.getRoot());
            this.b = b;
        }

        void bind(Movie movie) {
            b.tvTitle.setText(movie.getTitle());
            b.tvYear.setText(movie.getYear());
            String poster = movie.getPoster();

            if (poster == null || poster.equals("N/A")) {
                b.ivPoster.setImageResource(R.drawable.ic_movie_placeholder);
            } else {
                Glide.with(b.ivPoster)
                        .load(poster)
                        .placeholder(R.drawable.ic_movie_placeholder)
                        .error(R.drawable.ic_movie_placeholder)
                        .into(b.ivPoster);
            }

            b.getRoot().setOnClickListener(v -> {
                if (listener != null) {
                    listener.onMovieClick(movie);
                }
            });
            if (removeListener != null) {
                b.btnRemoveFavorite.setVisibility(View.VISIBLE);

                b.btnRemoveFavorite.setOnClickListener(v ->
                        removeListener.onRemoveFavorite(movie));
            } else {
                b.btnRemoveFavorite.setVisibility(View.GONE);
            }
        }
    }
}