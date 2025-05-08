package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameDetailActivity extends AppCompatActivity {

    private TextView gameNameTextView;
    private TextView gamePriceTextView;
    private TextView gameDescriptionTextView;

    private Button addToCartButton;  // Declare the Add to Cart button

    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_detail);

        gameNameTextView = findViewById(R.id.gameNameTextView);
        gamePriceTextView = findViewById(R.id.gamePriceTextView);
        gameDescriptionTextView = findViewById(R.id.gameDescriptionTextView);
        addToCartButton = findViewById(R.id.addToCartButton);  // Initialize the button


        // Get the game ID from the Intent. Ensure the key matches what you used in the sending activity.
        long gameId = getIntent().getLongExtra("video", -1);

        Log.d("GameDetailActivity", "Game ID received: " + gameId);

        if (gameId != -1) {
            // Fetch the game details from the database using the ID
            databaseExecutor.execute(() -> {
                // Use the gameId received from the Intent
               // Game game = MainActivity.getGameDatabase().gameDao().getGameById(gameId);

                // Fetch the game details from the database using the ID
                Video game = MainActivity.appDatabase.videoDao().getGameById(gameId);

                // Update the UI on the main thread
                runOnUiThread(() -> {
                    if (game != null) {
                        // Assuming your Game entity has a getName() method
                        gameNameTextView.setText(game.getName());
                        // Assuming your Game entity has a getPrice() method
                        gamePriceTextView.setText(String.valueOf(game.getPrice()));
                        // Assuming your Game entity has a getDescription() method
                        gameDescriptionTextView.setText(game.getDescription());
                        Log.d("GameDetailActivity", "Game details displayed: " + game.getName());

                        addToCartButton.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                addToCart(gameId); // Call addToCart with the gameId
                            }
                        });


                    } else {
                        gameNameTextView.setText("Game Not Found");
                        addToCartButton.setVisibility(View.GONE); // Hide the button if no game

                        gamePriceTextView.setText("");
                        gameDescriptionTextView.setText("");
                        Log.e("GameDetailActivity", "Game with ID " + gameId + " not found in the database.");
                    }
                });
            });
        }
    }

    private void addToCart(long gameId) {
        databaseExecutor.execute(() -> {
        });
    }
}