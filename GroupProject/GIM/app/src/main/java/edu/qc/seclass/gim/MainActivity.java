package edu.qc.seclass.gim;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.qc.seclass.gim.JsonReader;

public class MainActivity extends AppCompatActivity {
    private EditText gameNameEditText;
    private Button addGameButton;
    private static AppDatabase gameDatabase; // Assuming your database class is named AppDatabase

    public static CustomerDatabase customerDatabase;

    public static ShoppingCartDatabase shoppingCartDatabase;

    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();
    private GameDao gameDao;

    EditText editNameText;
    EditText editTextTextPassword;
    View loginButton; // Use View since it's a <View> in your XML
    View createAccountButton; // Use View since it's a <View> in your XML

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editNameText = findViewById(R.id.editNameText);
        editTextTextPassword = findViewById(R.id.editTextTextPassword);
        loginButton = findViewById(R.id.loginButton);

        createAccountButton = findViewById(R.id.createAccountButton);



        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = editNameText.getText().toString().trim();
                String password = editTextTextPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
                    return; // Important: Exit the listener if fields are empty
                }

                databaseExecutor.execute(new Runnable() {  // Use the ExecutorService
                    @Override
                    public void run() {
                        UserDao userDao = getCustomerDatabase().userDao(); // Get DAO on background thread
                        User user = userDao.getUserByUsername(username); //Corrected to User

                        if (user != null) {
                            // User found, now verify password
                            boolean passwordValid = PasswordSaltGenerator.verifyPassword(password, user.getHashedPassword(), user.getSalt());
                            if (passwordValid) {
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Intent intent = new Intent(MainActivity.this, SearchResultActivity.class); // Corrected class name
                                        Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                                        // Start your activity
                                        startActivity(intent); // Start the new activity

                                    }
                                });
                            } else {
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Toast.makeText(MainActivity.this, "Login failed: Incorrect password", Toast.LENGTH_SHORT).show();
                                    }
                                });
                            }
                        } else {
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(MainActivity.this, "Login failed: User not found", Toast.LENGTH_SHORT).show();
                                }
                            });
                        }
                    }
                });
            }
        });

        // Set an OnClickListener to the button

        createAccountButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // Create an Intent to start ActivityItemPage
                Intent intent = new Intent(MainActivity.this, CreateAccountPage.class); // Corrected class name
                startActivity(intent); // Start the new activity

            }
        });


        // Initialize the EditText and Button by finding their IDs in the layout
        // gameNameEditText = findViewById(R.id.gameNameEditText);
        // addGameButton = findViewById(R.id.gameAddButton);

        // Initialize the Room database (do this only once per application lifecycle)
        // "game_database" is the database name
        gameDatabase = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "games_database")
                .fallbackToDestructiveMigration().build();

        customerDatabase = Room.databaseBuilder(getApplicationContext(), CustomerDatabase.class, "customer_database")
                .fallbackToDestructiveMigration().build();

        shoppingCartDatabase = Room.databaseBuilder(getApplicationContext(), ShoppingCartDatabase.class, "shopping_cart_database")
                .fallbackToDestructiveMigration().build();



        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();




        ArrayList<Video> games;

        // save the game to the database
        String file = "";

        file = JsonReader.readJsonFromAssets(this, "switch_games.json");

        games = JsonParser.parseGameData(file);

        processGameDataFromAsset(games);

        file = JsonReader.readJsonFromAssets(this, "ps5_games.json");

        games = JsonParser.parseGameData(file);

        processGameDataFromAsset(games);

        file = JsonReader.readJsonFromAssets(this, "xbox_series_games.json");

        games = JsonParser.parseGameData(file);

        processGameDataFromAsset(games);




    }


    public void processGameDataFromAsset(ArrayList<Video> games) {
        databaseExecutor.execute(() -> {
            List<Video> gamesToInsert = new ArrayList<>();
            for (Video newGame : games) {
                // Check if a game with the same SKU already exists
                Video existingGame = (Video) gameDao.getGameBySku(newGame.getSku());

                if (existingGame == null) {
                    // If no game with the same SKU exists, add it for insertion
                    gamesToInsert.add(newGame);
                } else {
                    // Optionally, log or handle the duplicate game
                    //Log.d("MainActivity", "Duplicate game found (SKU: " + newGame.getSku() + "): " + newGame.getName());
                }
            }

            if (!gamesToInsert.isEmpty()) {
                gameDao.insertAll(gamesToInsert);
                runOnUiThread(() -> {
                   // Toast.makeText(this, gamesToInsert.size() + " new games added successfully", Toast.LENGTH_SHORT).show();
                });
            } else {
                runOnUiThread(() -> {
              //      Toast.makeText(this, "No new games to add (all were duplicates)", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }


    public static CustomerDatabase getCustomerDatabase() {
        return customerDatabase;
    }

    public static AppDatabase getGameDatabase(){ return gameDatabase;}

    public static ShoppingCartDatabase getShoppingCartDatabase() { return shoppingCartDatabase; }


}