package com.example.moviefinder.network;


import com.example.moviefinder.model.Movie;
import com.example.moviefinder.model.SearchResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

    public interface OmdbApi {

        @GET("/")
        Call<SearchResponse> search(@Query("apikey") String apiKey,
                                    @Query("s") String title,
                                    @Query("page") int page);

        @GET("/")
        Call<Movie> detail(@Query("apikey") String apiKey,
                           @Query("i") String imdbId,
                           @Query("plot") String plot);
    }

