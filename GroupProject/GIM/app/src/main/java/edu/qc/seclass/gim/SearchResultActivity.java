package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class SearchResultActivity extends AppCompatActivity {

    private RecyclerView searchResultsRecyclerView;
    private GameAdapter gameAdapter;
    private EditText searchEditText;
    private TextView noResultsTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_search_result);
        searchEditText = findViewById(R.id.searchEditText);
        searchResultsRecyclerView = findViewById(R.id.searchResultsRecyclerView);
        searchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        noResultsTextView = findViewById(R.id.noResultsTextView);
        noResultsTextView.setVisibility(View.GONE);
        Button shoppingCartButton = findViewById(R.id.shoppingCartButton);
        Button searchButton = findViewById(R.id.searchButton);

        shoppingCartButton.setOnClickListener(v -> {
           Intent intent = new Intent(SearchResultActivity.this, ShoppingCartActivity.class);
           startActivity(intent);
        });

        searchButton.setOnClickListener(v -> {
            String searchText = searchEditText.getText().toString().trim();

            if (searchText.isEmpty()) {
                Toast.makeText(SearchResultActivity.this, "Please type a game name", Toast.LENGTH_SHORT).show();
                return;
            }

            noResultsTextView.setVisibility(View.GONE);
            searchResultsRecyclerView.setVisibility(View.VISIBLE);

            MainActivity.executorService.execute(() -> {
                List<Game> gameSearchResults = new ArrayList<Game>();
                gameSearchResults.addAll(MainActivity.appDatabase.videoDao().getVideoGamesContainingName(searchText));
                gameSearchResults.addAll(MainActivity.appDatabase.boardDao().getBoardGamesContainingName(searchText));
                gameSearchResults.addAll(MainActivity.appDatabase.cardDao().getCardGamesContainingName(searchText));

                runOnUiThread(() -> {
                    if (gameSearchResults != null && !gameSearchResults.isEmpty()) {
                        gameAdapter = new GameAdapter(gameSearchResults);
                        searchResultsRecyclerView.setAdapter(gameAdapter);
                    }
                    else {
                        searchResultsRecyclerView.setVisibility(View.GONE);
                        noResultsTextView.setVisibility(View.VISIBLE);
                    }
                });

                Log.d("SearchButton", "Search button clicked. Search text: " + searchText);
            });
        });
    }
}