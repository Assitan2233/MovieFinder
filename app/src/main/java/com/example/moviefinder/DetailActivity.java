package com.example.moviefinder;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.TextView;

import com.example.moviefinder.data.FavoritesStore;

public class DetailActivity extends AppCompatActivity {
    private String imdbId;
    public static final String EXTRA_IMDB_ID = "extra_imdb_id";
    public static final String EXTRA_TITLE = "extra_title";
    public static final String EXTRA_YEAR = "extra_year";
    private FavoritesStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        imdbId = getIntent().getStringExtra(EXTRA_IMDB_ID);
        String title = getIntent().getStringExtra(EXTRA_TITLE);
        String year = getIntent().getStringExtra(EXTRA_YEAR);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvYear = findViewById(R.id.tvDetailYear);

        tvTitle.setText(title);
        tvYear.setText(year);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnShare = findViewById(R.id.btnShare);
        Button btnFavorite = findViewById(R.id.btnFavorite);
        store = new FavoritesStore(this);

        btnFavorite.setText(store.isFavorite(imdbId)
                ? R.string.btn_remove_favorite
                : R.string.btn_add_favorite);
        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, title + " (" + year + ")");
            startActivity(Intent.createChooser(shareIntent, "Partager le film"));
        });
        btnFavorite.setOnClickListener(v -> {
            store.toggle(imdbId);

            btnFavorite.setText(store.isFavorite(imdbId)
                    ? R.string.btn_remove_favorite
                    : R.string.btn_add_favorite);
        });
    }
}
