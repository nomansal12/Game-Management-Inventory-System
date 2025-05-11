package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameDetailActivity extends AppCompatActivity {

    private TextView gameNameTextView;
    private TextView gamePriceTextView;
    private TextView gameDescriptionTextView;

    private Button decrementButton;
    private Button incrementButton;
    private EditText quantityEditText; // Changed to EditText
    private int quantity = 1; // Start with 1, and enforce >= 1

    private Button addToCartButton;  // Declare the Add to Cart button

    private Button backButton;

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


        // Initialize the buttons and the EditText
        decrementButton = findViewById(R.id.decrementButton);
        incrementButton = findViewById(R.id.incrementButton);
        quantityEditText = findViewById(R.id.quantityEditText); // Find the EditText
        backButton = findViewById(R.id.backButton); // Initialize Button

        //set the input type to only accept numbers.
        quantityEditText.setInputType(InputType.TYPE_CLASS_NUMBER);


        // Set the initial quantity in the EditText
        quantityEditText.setText(String.valueOf(quantity));

        // Set click listener for the increment button
        incrementButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantity++;
                quantityEditText.setText(String.valueOf(quantity));
            }
        });

        // Set click listener for the decrement button
        decrementButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (quantity > 1) { // Only decrement if quantity is greater than 1
                    quantity--;
                    quantityEditText.setText(String.valueOf(quantity));
                }
                // Optionally, you could display a message to the user that the quantity cannot be less than 1.
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameDetailActivity.this, SearchResultActivity.class);
                startActivity(intent);

            }

        });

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


            CartItem cartItem = new CartItem(gameId, quantity);

            // if this is the first unique video game , add it to the cart
            if (MainActivity.appDatabase.cartItemDao().getCartItemByGameId(gameId) == null)
            {
                MainActivity.appDatabase.cartItemDao().insertCartItem(cartItem);
            }
            else{

                // update quantity of existing cart item
                CartItem ci = MainActivity.appDatabase.cartItemDao().getCartItemByGameId(gameId);
                ci.setQuantity(ci.getQuantity() + quantity);
                MainActivity.appDatabase.cartItemDao().updateCartItem(ci);

            }


            runOnUiThread(() -> {
                Toast.makeText(GameDetailActivity.this, "Added to Cart", Toast.LENGTH_SHORT).show();
            });

            Intent intent = new Intent(this, SearchResultActivity.class); // Corrected class name
            startActivity(intent); // Start the new activity

        });
    }
}