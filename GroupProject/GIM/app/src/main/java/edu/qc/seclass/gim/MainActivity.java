package edu.qc.seclass.gim;

import static edu.qc.seclass.gim.JsonParser.readApiKeyFromJson;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;



import edu.qc.seclass.gim.JsonReader;

public class MainActivity extends AppCompatActivity {
    private final Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private EditText gameNameEditText;
    private Button addGameButton;
    private static AppDatabase gameDatabase; // Assuming your database class is named AppDatabase

    public static CustomerDatabase customerDatabase;

    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();
    private GameDao gameDao;

    EditText editNameText;
    EditText editTextTextPassword;
    View loginButton; // Use View since it's a <View> in your XML
    View createAccountButton; // Use View since it's a <View> in your XML

 //   private static final String API_KEY = "d9b5cb4221474bfe8ee713cdcda94b97";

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


        this.deleteDatabase("games_database");


        // Initialize the EditText and Button by finding their IDs in the layout
        // gameNameEditText = findViewById(R.id.gameNameEditText);
        // addGameButton = findViewById(R.id.gameAddButton);

        // Initialize the Room database (do this only once per application lifecycle)
        // "game_database" is the database name
        gameDatabase = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "games_database")
                .fallbackToDestructiveMigration().build();

        customerDatabase = Room.databaseBuilder(getApplicationContext(), CustomerDatabase.class, "customer_database")
                .fallbackToDestructiveMigration().build();





        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();

        ArrayList<Video> games;
        String file;

        file = JsonReader.readJsonFromAssets(this, "ps5_games.json");

        games = JsonParser.parseGameData(file, "ps5_games");

        call(games);

        file = JsonReader.readJsonFromAssets(this, "xbox_series_games.json");

        games = JsonParser.parseGameData(file, "xbox_series_games");

        call(games);


        // save the game to the database
        file = JsonReader.readJsonFromAssets(this, "switch_games.json");

        games = JsonParser.parseGameData(file, "switch_games");





    }

    public void call1() {
        databaseExecutor.execute(() -> {
            try {
                // 1. Read the API key from the JSON file
                String apiKey = "d9b5cb4221474bfe8ee713cdcda94b97";
                if (apiKey == null || apiKey.isEmpty()) {
                    Log.e("API_KEY_ERROR", "API key is null or empty.  Check JsonParser and switch_games.json.");
                    return; // IMPORTANT: Exit if the API key is invalid
                }

                // 2. Use the API key to construct the URL and make the API call
                String apiUrl = "https://api.rawg.io/api/games?key="+ apiKey+"&search=Grand%20Theft%20Auto";
                URL url = new URL(apiUrl);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();

                try {
                    connection.setRequestMethod("GET");
                    int responseCode = connection.getResponseCode();
                    Log.d("HTTP_REQUEST", "URL: " + apiUrl); // Log the URL
                    Log.d("HTTP_RESPONSE", "Response Code: " + responseCode);

                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        StringBuilder response = new StringBuilder();
                        try (BufferedReader reader = new BufferedReader(
                                new InputStreamReader(connection.getInputStream()))) {
                            String line;
                            while ((line = reader.readLine()) != null) {
                                response.append(line);
                            }
                        }
                        Log.d("API_RESPONSE", "Full API Response:\n" + response.toString()); // Label the log
                        // Parse the JSON response here...
                    } else {
                        Log.e("HTTP_ERROR", "Request failed with code: " + responseCode); // Use Log.e for errors
                        // Consider reading the error stream from the connection to get more details
                        try (BufferedReader errorReader = new BufferedReader(new InputStreamReader(connection.getErrorStream()))) {
                            String errorLine;
                            StringBuilder errorResponse = new StringBuilder();
                            if(connection.getErrorStream() != null){
                                while ((errorLine = errorReader.readLine()) != null) {
                                    errorResponse.append(errorLine);
                                }
                                Log.e("HTTP_ERROR", "Error Response from Server:\n" + errorResponse.toString());
                            }

                        } catch(IOException e){
                            Log.e("HTTP_ERROR", "Error reading error stream", e);
                        }
                    }
                } finally {
                    connection.disconnect();
                }

            } catch (IOException e) {
                // Handle file reading or network errors
                e.printStackTrace();
                Log.e("IO_ERROR", "Error reading JSON file or making HTTP request: " + e.getMessage(), e); // Use Log.e
            } catch (Exception e) {
                Log.e("UNEXPECTED_ERROR", "An unexpected error occurred: " + e.getMessage(), e);
            }
        });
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
                }
            }

            if (!gamesToInsert.isEmpty()) {
                gameDao.insertAll(gamesToInsert);
                runOnUiThread(() -> {
                    Toast.makeText(this, gamesToInsert.size() + " new games added successfully", Toast.LENGTH_SHORT).show();
                });
            } else {
                runOnUiThread(() -> {
                    Toast.makeText(this, "No new games to add (all were duplicates)", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }




}