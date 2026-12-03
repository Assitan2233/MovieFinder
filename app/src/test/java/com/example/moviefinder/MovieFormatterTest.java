package com.example.moviefinder;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.moviefinder.util.MovieFormatter;

import org.junit.Test;

public class MovieFormatterTest {

    @Test
    public void valueOrDefault_null_returnsDefault() {
        assertEquals("Non renseigné",
                MovieFormatter.valueOrDefault(null));
    }

    @Test
    public void valueOrDefault_na_returnsDefault() {
        assertEquals("Non renseigné",
                MovieFormatter.valueOrDefault("N/A"));
    }

    @Test
    public void valueOrDefault_text_isTrimmed() {
        assertEquals("Drame",
                MovieFormatter.valueOrDefault("               Drame "));
    }

    @Test
    public void hasPoster_na_isFalse() {
        assertFalse(MovieFormatter.hasPoster("N/A"));
        assertTrue(MovieFormatter.hasPoster(
                "https://exemple.com/a.jpg"));
    }
}