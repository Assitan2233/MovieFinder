package com.example.moviefinder.model;

import java.util.ArrayList;
import java.util.List;

public final class FakeData {

    private FakeData() { }

    public static List<Movie> movies() {
        List<Movie> list = new ArrayList<>();

        list.add(new Movie("tt1375666", "Interstellar", "2010", null));
        list.add(new Movie("tt0468569", "The Dark Knight", "2008", null));
        list.add(new Movie("tt0133093", "The Matrix", "1999", null));
        list.add(new Movie("tt0111161", "The Shawshank Redemption", "1994", null));
        list.add(new Movie("tt0109830", "Forrest Gump", "1994", null));
        list.add(new Movie("tt0137523", "Fight Club", "1999", null));
        list.add(new Movie("tt0120737", "The Lord of the Rings", "2001", null));
        list.add(new Movie("tt0110912", "Pulp Fiction", "1994", null));
        list.add(new Movie("tt1375667", "Interstellar", "2014", null));
        list.add(new Movie("tt0816692", "Inception", "2014", null));

        return list;
    }
}