package com.example.moviefinder;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.moviefinder.adapter.MovieAdapter;
import com.example.moviefinder.data.FavoritesStore;
import com.example.moviefinder.model.FakeData;
import com.example.moviefinder.model.Movie;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import android.widget.TextView;
import android.view.View;

public class FavoritesActivity extends AppCompatActivity {
    private RecyclerView rv;
    private TextView tvEmpty;
    private FavoritesStore store;
    private MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        rv = findViewById(R.id.rvFavorites);
        tvEmpty = findViewById(R.id.tvEmpty);
        rv.setLayoutManager(new LinearLayoutManager(this));

         store = new FavoritesStore(this);

        adapter = new MovieAdapter(
                movie -> {
                    Intent intent = new Intent(FavoritesActivity.this, DetailActivity.class);
                    intent.putExtra(DetailActivity.EXTRA_IMDB_ID, movie.getImdbId());
                    startActivity(intent);
                },
                movie -> {
                    store.toggle(movie.getImdbId());

                    List<Movie> updatedFavorites = new ArrayList<>();

                    for (Movie film : FakeData.movies()) {
                        if (store.isFavorite(film.getImdbId())) {
                            updatedFavorites.add(film);
                        }
                    }

                    adapter.setMovies(updatedFavorites);
                    tvEmpty.setVisibility(updatedFavorites.isEmpty() ? View.VISIBLE : View.GONE);
                }
        );

        rv.setAdapter(adapter);

    }
    @Override
    protected void onResume() {
        super.onResume();
        List<Movie> favorites = new ArrayList<>();

        for (Movie movie : FakeData.movies()) {
            if (store.isFavorite(movie.getImdbId())) {
                favorites.add(movie);
            }
        }

        adapter.setMovies(favorites);

        tvEmpty.setVisibility(favorites.isEmpty() ? View.VISIBLE : View.GONE);

    }

}