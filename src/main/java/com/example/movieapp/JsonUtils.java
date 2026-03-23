package com.example.movieapp;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;

public class JsonUtils {

    public static ArrayList<Movie> readMovies(Context context) {
        ArrayList<Movie> list = new ArrayList<>();

        try {
            InputStream is = context.getAssets().open("movies.json");

            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");

            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {
                try {
                    JSONObject obj = array.getJSONObject(i);

                    String title = obj.optString("title", "Unknown");
                    int year = obj.optInt("year", 0);
                    String genre = obj.optString("genre", "Unknown");

                    Movie movie = new Movie(title, year, genre);
                    list.add(movie);

                } catch (Exception e) {
                    // skip wrong item
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}