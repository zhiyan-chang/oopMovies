package com.example.oopmovies;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movies = new ArrayList<>();

        try {
            InputStream inputStream = context.getAssets().open("movies.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }

            reader.close();

            JSONArray jsonArray = new JSONArray(builder.toString());

            for (int i = 0; i < jsonArray.length(); i++) {
                try {
                    JSONObject object = jsonArray.getJSONObject(i);

                    String title = object.optString("title", "Unknown Title");

                    Integer year = 0;
                    if (object.has("year")) {
                        Object yearObject = object.get("year");
                        if (yearObject instanceof Integer) {
                            year = (Integer) yearObject;
                        } else if (yearObject instanceof String) {
                            try {
                                year = Integer.parseInt((String) yearObject);
                            } catch (Exception e) {
                                year = 0;
                            }
                        } else {
                            year = 0;
                        }
                    }

                    String genre = object.optString("genre", "Unknown Genre");
                    String poster = object.optString("poster", "no_poster");

                    if (year < 0) {
                        year = 0;
                    }

                    Movie movie = new Movie(title, year, genre, poster);
                    movies.add(movie);

                } catch (Exception e) {
                    Log.e("JsonUtils", "Invalid movie object at index " + i, e);
                }
            }

        } catch (Exception e) {
            Log.e("JsonUtils", "Error loading JSON file", e);
        }

        return movies;
    }
}