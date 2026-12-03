package com.example.moviefinder.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.moviefinder.model.Movie;

import java.util.List;

@Dao
public interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Movie movie);

    @Delete
    void delete(Movie movie);

    @Query("SELECT * FROM favorites ORDER BY title")
    LiveData<List<Movie>> getAll();

    @Query("SELECT COUNT(*) FROM favorites WHERE imdbId = :id")
    LiveData<Integer> countById(String id);
    @Query("SELECT COUNT(*) FROM favorites WHERE imdbId = :id")
    int countByIdSync(String id);
}