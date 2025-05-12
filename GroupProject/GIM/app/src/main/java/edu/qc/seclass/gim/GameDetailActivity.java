package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


public class GameDetailActivity extends AppCompatActivity {

    private TextView gameNameTextView;
    private TextView gamePriceTextView;
    private TextView gameDescriptionTextView;
    private Button decrementButton;
    private Button incrementButton;
    private EditText quantityEditText;
    private int quantity = 1;
    private Button addToCartButton;
    private long gameId;
    private String gameType;
    private Game game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_detail);

        gameId = getIntent().getLongExtra("gameId", 0L);
        gameType = getIntent().getStringExtra("gameType");

        gameNameTextView = findViewById(R.id.gameNameTextView);
        gamePriceTextView = findViewById(R.id.gamePriceTextView);
        gameDescriptionTextView = findViewById(R.id.gameDescriptionTextView);
        addToCartButton = findViewById(R.id.addToCartButton);
        decrementButton = findViewById(R.id.decrementButton);
        incrementButton = findViewById(R.id.incrementButton);
        quantityEditText = findViewById(R.id.quantityEditText);
        Button backButton = findViewById(R.id.backButton);

        quantityEditText.setInputType(InputType.TYPE_CLASS_NUMBER);
        quantityEditText.setText(String.valueOf(quantity));

        incrementButton.setOnClickListener(v -> {
            quantity++;
            quantityEditText.setText(String.valueOf(quantity));
        });

        decrementButton.setOnClickListener(v -> {
            if (quantity > 1) { // Only decrement if quantity is greater than 1
                quantity--;
                quantityEditText.setText(String.valueOf(quantity));
            }
        });

        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(GameDetailActivity.this, SearchResultActivity.class);
            startActivity(intent);

        });

        MainActivity.executorService.execute(() -> {

            if(gameType.equals("video")) {
                game = MainActivity.appDatabase.videoDao().getVideoGameById(gameId);
            }

            if(gameType.equals("card")) {
                game = MainActivity.appDatabase.cardDao().getCardGameById(gameId);
            }

            if(gameType.equals("board")) {
                game = MainActivity.appDatabase.boardDao().getBoardGameById(gameId);
            }

            runOnUiThread(() -> {
                gameNameTextView.setText(game.getName());
                // Assuming your Game entity has a getPrice() method
                gamePriceTextView.setText(String.valueOf(game.getPrice()));
                // Assuming your Game entity has a getDescription() method
                gameDescriptionTextView.setText(game.getDescription());
                Log.d("GameDetailActivity", "Game details displayed: " + game.getName());

                addToCartButton.setOnClickListener(v -> {
                    addToCart(gameId); // Call addToCart with the gameId
                });
            });
        });
    }

    private void addToCart(long gameId) {
        MainActivity.executorService.execute(() -> {


            CartItem cartItem = new CartItem(gameId, quantity, 0);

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