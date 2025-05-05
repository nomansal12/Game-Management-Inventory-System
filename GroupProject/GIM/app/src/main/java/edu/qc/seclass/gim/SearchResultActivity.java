package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;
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

    private TextView resultTextView;
    private Button searchButton;
    private EditText searchEditText;
    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_result);

        searchButton = findViewById(R.id.searchButton);
        resultTextView = findViewById(R.id.resultTextView);
        searchEditText = findViewById(R.id.searchEditText);

        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String searchText = searchEditText.getText().toString().trim(); // Get the search text

                databaseExecutor.execute(() -> {
                    List<Video> searchResults = MainActivity.getGameDatabase().gameDao().getGamesContainingName(searchText);


                    if (searchResults != null && !searchResults.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        for (Video video : searchResults) {
                            sb.append(video.getName()).append("\n"); // Or display other information
                            sb.append(video.getPlatform()).append("\n\n");

                        }
                        runOnUiThread(() -> {
                            resultTextView.setText(sb.toString().trim());
                        });
                    } else {
                        runOnUiThread(() -> {
                            resultTextView.setText("No games found matching: " + searchText);
                        });
                    }
                });
                Log.d("SearchButton", "Search button clicked. Search text: " + searchText);
            }
        });
    }
}