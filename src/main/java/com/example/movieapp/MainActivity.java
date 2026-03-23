package com.example.movieapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView textError;
    ArrayList<Movie> list;
    MovieAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.movieRecyclerView);
        textError = findViewById(R.id.textError);

        list = new ArrayList<>();
        adapter = new MovieAdapter(this, list);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadData();
    }

    public void loadData() {
        ArrayList<Movie> data = JsonUtils.readMovies(this);

        if (data.size() == 0) {
            textError.setText("No movies found.");
        } else {
            list.clear();
            list.addAll(data);
            adapter.notifyDataSetChanged();
            textError.setText("");
        }
    }
}