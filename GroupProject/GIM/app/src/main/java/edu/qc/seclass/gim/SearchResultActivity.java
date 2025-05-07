package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SearchResultActivity extends AppCompatActivity {

    private RecyclerView searchResultsRecyclerView;
    private VideoAdapter videoAdapter;
    private Button searchButton;
    private EditText searchEditText;
    private TextView noResultsTextView;
    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_result);

        searchButton = findViewById(R.id.searchButton);
        searchEditText = findViewById(R.id.searchEditText);
        searchResultsRecyclerView = findViewById(R.id.searchResultsRecyclerView);
        searchResultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        noResultsTextView = findViewById(R.id.noResultsTextView);
        noResultsTextView.setVisibility(View.GONE);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String searchText = searchEditText.getText().toString().trim();

//                if (searchText != null && searchText.equalsIgnoreCase("Pokémon")) {
//                    searchText = "pokemon";
//                }

                // Clear previous results
                if (videoAdapter != null) {
                    videoAdapter.setVideoList(List.of());
                }
                noResultsTextView.setVisibility(View.GONE);
                searchResultsRecyclerView.setVisibility(View.VISIBLE);

                databaseExecutor.execute(() -> {
                    List<Video> searchResults = MainActivity.getGameDatabase().gameDao().getGamesContainingName(searchText);


                    runOnUiThread(() -> {
                        if (searchResults != null && !searchResults.isEmpty()) {
                            videoAdapter = new VideoAdapter(searchResults);
                            searchResultsRecyclerView.setAdapter(videoAdapter);
                        } else {
                            searchResultsRecyclerView.setVisibility(View.GONE);
                            noResultsTextView.setVisibility(View.VISIBLE);
                        }
                    });
                    Log.d("SearchButton", "Search button clicked. Search text: " + searchText);
                });
            }
        });
    }
}