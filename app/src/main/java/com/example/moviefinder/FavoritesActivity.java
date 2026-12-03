package com.example.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moviefinder.adapter.MovieAdapter;
import com.example.moviefinder.data.AppDatabase;
import com.example.moviefinder.data.FavoriteDao;
import com.example.moviefinder.model.Movie;

public class FavoritesActivity extends AppCompatActivity {

    private RecyclerView rv;
    private TextView tvEmpty;
    private MovieAdapter adapter;
    private FavoriteDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        rv = findViewById(R.id.rvFavorites);
        tvEmpty = findViewById(R.id.tvEmpty);

        rv.setLayoutManager(new LinearLayoutManager(this));

        // Initialiser Room
        dao = AppDatabase.get(this).favoriteDao();

        // Initialiser l'adaptateur
        adapter = new MovieAdapter(
                movie -> {
                    Intent intent = new Intent(
                            FavoritesActivity.this,
                            DetailActivity.class
                    );

                    intent.putExtra(
                            DetailActivity.EXTRA_IMDB_ID,
                            movie.getImdbId()
                    );

                    intent.putExtra(
                            DetailActivity.EXTRA_TITLE,
                            movie.getTitle()
                    );

                    intent.putExtra(
                            DetailActivity.EXTRA_YEAR,
                            movie.getYear()
                    );

                    startActivity(intent);
                },
                movie -> {
                    // Retirer le film des favoris
                    AppDatabase.IO.execute(() -> dao.delete(movie));
                }
        );

        rv.setAdapter(adapter);

        // Observer les favoris enregistrés dans Room
        dao.getAll().observe(this, favorites -> {

            adapter.setMovies(favorites);

            if (favorites == null || favorites.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                rv.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                rv.setVisibility(View.VISIBLE);
            }
        });
    }
}