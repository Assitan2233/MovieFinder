package com.example.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.moviefinder.adapter.MovieAdapter;
import com.example.moviefinder.databinding.ActivityMainBinding;
import com.example.moviefinder.model.Movie;
import com.example.moviefinder.viewmodel.MovieViewModel;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MovieAdapter adapter;
    private MovieViewModel viewModel;

    private static final String TAG = "MovieFinder";

    private boolean hasSearched = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        viewModel = new ViewModelProvider(this)
                .get(MovieViewModel.class);

        // Initialiser l'adaptateur
        adapter = new MovieAdapter(movie -> {
            Intent intent = new Intent(this, DetailActivity.class);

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
        });

        // Configurer le RecyclerView
        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(
                        this,
                        getResources().getInteger(R.integer.span_count)
                )
        );

        binding.rvMovies.setAdapter(adapter);

        // Observer la liste des films
        binding.tvMessage.setText("Saisissez un titre puis appuyez sur Rechercher");

        viewModel.getMovies().observe(this, (List<Movie> list) -> {

            adapter.setMovies(list);

            if (list != null && !list.isEmpty()) {
                binding.tvMessage.setText("");
            } else if (hasSearched) {
                binding.tvMessage.setText("Aucun film trouvé");
            } else {
                binding.tvMessage.setText(
                        "Saisissez un titre puis appuyez sur Rechercher"
                );
            }
        });

        // Observer le chargement
        viewModel.getLoading().observe(this, isLoading -> {

            binding.progress.setVisibility(
                    Boolean.TRUE.equals(isLoading)
                            ? View.VISIBLE
                            : View.GONE
            );

            if (Boolean.TRUE.equals(isLoading)) {
                binding.tvMessage.setText("Recherche en cours...");
            }
        });

        // Observer les erreurs
        viewModel.getError().observe(this, msg -> {

            if (msg != null) {
                binding.tvMessage.setText(msg);
            }
        });

        // Gérer les marges de la fenêtre
        ViewCompat.setOnApplyWindowInsetsListener(
                binding.getRoot(),
                (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        // Bouton Rechercher
        binding.btnSearch.setOnClickListener(
                v -> onSearchClicked()
        );
    }

    // Créer le menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    // Gérer les éléments du menu
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.action_favorites) {

            startActivity(
                    new Intent(this, FavoritesActivity.class)
            );

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Effectuer une recherche
    private void onSearchClicked() {

        String query = binding.etQuery.getText()
                .toString()
                .trim();

        if (query.isEmpty()) {
            binding.tvMessage.setText("Veuillez saisir un titre de film");
            return;
        }

        hasSearched = true;

        binding.tvMessage.setText("Recherche en cours...");

        viewModel.search(query);
    }

    // Cycle de vie de l'activité
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }
}