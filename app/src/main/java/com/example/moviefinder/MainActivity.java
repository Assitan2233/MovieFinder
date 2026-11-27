package com.example.moviefinder;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.moviefinder.model.FakeData;
import com.example.moviefinder.adapter.MovieAdapter;
import com.example.moviefinder.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.List;
import com.example.moviefinder.model.Movie;
import androidx.recyclerview.widget.GridLayoutManager;
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MovieAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new MovieAdapter(movie ->
                Toast.makeText(this, movie.getTitle(), Toast.LENGTH_SHORT).show());

        binding.rvMovies.setLayoutManager(
                new GridLayoutManager(this, getResources().getInteger(R.integer.span_count)));
        binding.rvMovies.setAdapter(adapter);
        adapter.setMovies(FakeData.movies());

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }

    private void onSearchClicked() {
        String query = binding.etQuery.getText().toString().trim();

        List<Movie> result = new ArrayList<>();

        for (Movie m : FakeData.movies()) {
            if (m.getTitle().toLowerCase().contains(query.toLowerCase())) {
                result.add(m);
            }
        }

        adapter.setMovies(result);

        binding.tvMessage.setText(result.isEmpty()
                ? getString(R.string.msg_no_result)
                : getString(R.string.msg_welcome));
    }
}