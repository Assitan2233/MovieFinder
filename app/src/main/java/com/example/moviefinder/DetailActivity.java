package com.example.moviefinder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.moviefinder.data.AppDatabase;
import com.example.moviefinder.data.FavoriteDao;
import com.example.moviefinder.data.MovieRepository;
import com.example.moviefinder.model.Movie;
import com.example.moviefinder.util.MovieFormatter;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";
    public static final String EXTRA_IMDB_ID = "extra_imdb_id";

    private String imdbId;
    private Movie currentMovie;
    private FavoriteDao dao;
    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);

        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);

        ImageView ivPoster = findViewById(R.id.ivDetailPoster);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvYear = findViewById(R.id.tvDetailYear);
        TextView tvGenre = findViewById(R.id.tvDetailGenre);
        TextView tvDirector = findViewById(R.id.tvDetailDirector);
        TextView tvRuntime = findViewById(R.id.tvDetailRuntime);
        TextView tvRating = findViewById(R.id.tvDetailRating);
        TextView tvPlot = findViewById(R.id.tvDetailPlot);

        Button btnShare = findViewById(R.id.btnShare);
        Button btnFavorite = findViewById(R.id.btnFavorite);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });

        // Initialisation de Room
        dao = AppDatabase.get(this).favoriteDao();

        // Observer l'état du favori
        dao.countById(imdbId).observe(this, count -> {
            isFavorite = count != null && count > 0;

            btnFavorite.setText(isFavorite
                    ? R.string.btn_remove_favorite
                    : R.string.btn_add_favorite);
        });

        // Récupérer les détails du film depuis OMDb
        MovieRepository repository = new MovieRepository();

        repository.detail(imdbId, new MovieRepository.ResultCallback<Movie>() {

            @Override
            public void onSuccess(Movie movie) {

                currentMovie = movie;

                tvTitle.setText(MovieFormatter.valueOrDefault(movie.getTitle()));
                tvYear.setText(MovieFormatter.valueOrDefault(movie.getYear()));
                tvGenre.setText(MovieFormatter.valueOrDefault(movie.getGenre()));
                tvDirector.setText(MovieFormatter.valueOrDefault(movie.getDirector()));
                tvRuntime.setText(MovieFormatter.valueOrDefault(movie.getRuntime()));
                tvRating.setText(MovieFormatter.valueOrDefault(movie.getImdbRating()));
                tvPlot.setText(MovieFormatter.valueOrDefault(movie.getPlot()));

                if (MovieFormatter.hasPoster(movie.getPoster())) {

                    Glide.with(DetailActivity.this)
                            .load(movie.getPoster())
                            .placeholder(R.drawable.ic_movie_placeholder)
                            .error(R.drawable.ic_movie_placeholder)
                            .into(ivPoster);

                } else {

                    ivPoster.setImageResource(
                            R.drawable.ic_movie_placeholder);
                }
            }

            @Override
            public void onError(String message) {
                Toast.makeText(
                        DetailActivity.this,
                        message,
                        Toast.LENGTH_LONG
                ).show();
            }
        });

        // Partager le film
        btnShare.setOnClickListener(v -> {
            String shareText = currentMovie != null
                    ? currentMovie.getTitle() + " (" + currentMovie.getYear() + ")"
                    : "Découvrez ce film";

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Partager le film"
            ));
        });

        // Ajouter ou retirer des favoris avec Room
        btnFavorite.setOnClickListener(v -> {

            if (currentMovie == null) {
                Toast.makeText(
                        this,
                        "Les détails du film ne sont pas encore chargés",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            if (isFavorite) {
                AppDatabase.IO.execute(() -> dao.delete(currentMovie));
            } else {
                AppDatabase.IO.execute(() -> dao.insert(currentMovie));
            }
        });
    }
}