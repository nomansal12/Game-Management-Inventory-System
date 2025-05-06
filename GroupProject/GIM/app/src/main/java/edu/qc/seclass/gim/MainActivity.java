package edu.qc.seclass.gim;

import static edu.qc.seclass.gim.JsonParser.readApiKeyFromJson;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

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
    public static AppDatabase appDatabase; // Assuming your database class is named AppDatabase
    public static ExecutorService executorService = Executors.newFixedThreadPool(4);
    public static Handler mainThreadHandler = new Handler(Looper.getMainLooper());
    private EditText gameNameEditText;
    private EditText editTextTextPassword;
    private View loginButton; // Use View since it's a <View> in your XML
    private View createAccountButton; // Use View since it's a <View> in your XML
    private Button addGameButton;
    private VideoDao videoDao;
    private CustomerDao customerDao;

 //   private static final String API_KEY = "d9b5cb4221474bfe8ee713cdcda94b97";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        setContentView(R.layout.activity_signup);


        this.deleteDatabase("app_database");

        appDatabase = AppDatabase.getDatabase(this);
        videoDao = appDatabase.videoDao();
        customerDao = appDatabase.customerDao();


        ArrayList<Video> games;
        String file;
        file = JsonReader.readJsonFromAssets(this, "ps5_games.json");
        games = JsonParser.parseGameData(file, "ps5_games");
        file = JsonReader.readJsonFromAssets(this, "xbox_series_games.json");
        games = JsonParser.parseGameData(file, "xbox_series_games");
        // save the game to the database
        file = JsonReader.readJsonFromAssets(this, "switch_games.json");
        games = JsonParser.parseGameData(file, "switch_games");

        processGameDataFromAsset(games);

        setContentView(R.layout.activity_main);
        EditText editNameText = findViewById(R.id.editNameText);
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

                executorService.execute(new Runnable() {  // Use the ExecutorService
                    @Override
                    public void run() {

                        Customer user = customerDao.getCustomerByUsername(username); //Corrected to User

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
    }


    public void api_call() {
        executorService.execute(() -> {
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

        Button lButton = (Button) findViewById(R.id.view3);
    }

    public void processGameDataFromAsset(ArrayList<Video> games) {
        executorService.execute(() -> {
            List<Video> gamesToInsert = new ArrayList<>();
            for (Video newGame : games) {

                gamesToInsert.add(newGame);
                // Check if a game with the same SKU already exists

                Video existingGame = videoDao.getVideoGameBySku(newGame.getSku());

        // Execute the database insertion in a background thread
    }

    private void insertGameIntoDatabase() {
        // Create a new Game object
        //the Game constructor was never defined, so im hardcoding it here
       // Game game = new Game(1,"GAME001",name,"Game Co",50.00,"This is a test",null,10,"RPG","Teen","No","Medium","40 hours");


        // Create a new Game object
        Game game = new Game();


        // game.setSku("GAME001");
        //game.setGameId(123);
        // game.setName(name);
        // game.setGenre("RPG");
        // game.setAgeRating("Teen");
        // game.setMultiplayer("No");
        //  game.setDifficulty("Medium");
        // game.setAveragePlayLength("40 hours");

        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();

        // Insert the game on a background thread
        new Thread(() -> {
            // adds the game object to the database
            // Optionally, update the UI on the main thread after successful insertion
            runOnUiThread(() -> {
                Toast.makeText(MainActivity.this, "Game added successfully", Toast.LENGTH_SHORT).show();
                //  gameNameEditText.setText(name);
            });
        }).start();

        // clear the game that the user typed
        gameNameEditText.setText("");
    }

    private View.OnClickListener buttonListener = new View.OnClickListener() {
        public void onClick(View v) {
            int loginID = R.id.view3;
            int buttonID = v.getId();
            // do something when the button is clicked
            // Yes we will handle click here but which button clicked??? We don't know
            if (buttonID == loginID) {
                EditText username = (EditText) findViewById(R.id.editTextText);
                EditText password = (EditText) findViewById(R.id.editTextTextPassword);
                String login1 = username.getText().toString();
                String login2 = password.getText().toString();

            if (!gamesToInsert.isEmpty()) {
                for(Video newGame : games) {
                    videoDao.insert(newGame);
                }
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