package com.example.moviefinder.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.moviefinder.model.FakeData;
import com.example.moviefinder.model.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieViewModel extends ViewModel {

    private final MutableLiveData<List<Movie>> movies =
            new MutableLiveData<>(FakeData.movies());

    public LiveData<List<Movie>> getMovies() {
        return movies;
    }

    public void searchMovies(String query) {
        List<Movie> result = new ArrayList<>();

        for (Movie movie : FakeData.movies()) {
            if (movie.getTitle().toLowerCase()
                    .contains(query.toLowerCase())) {
                result.add(movie);
            }
        }

        movies.setValue(result);
    }
}