package com.example.moviefinder.data;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.moviefinder.model.Movie;

import java.util.List;
import java.util.concurrent.Executors;

public class FavoritesStore {

    private final FavoriteDao dao;

    public FavoritesStore(Context context) {
        dao = AppDatabase.get(context).favoriteDao();
    }

    public LiveData<List<Movie>> getAll() {
        return dao.getAll();
    }

    public void add(Movie movie) {
        AppDatabase.IO.execute(() -> dao.insert(movie));
    }

    public void remove(Movie movie) {
        AppDatabase.IO.execute(() -> dao.delete(movie));
    }

    public void toggle(Movie movie) {
        AppDatabase.IO.execute(() -> {
            Integer count = dao.countByIdSync(movie.getImdbId());
            if (count != null && count > 0) {
                dao.delete(movie);
            } else {
                dao.insert(movie);
            }
        });
    }
}