package edu.qc.seclass.gim;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    public static AppDatabase appDatabase;
    public static ExecutorService executorService = Executors.newFixedThreadPool(4);
    private EditText editTextTextPassword;
    private VideoDao videoDao;
    private EditText editNameText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        appDatabase = AppDatabase.getDatabase(this);
        videoDao = appDatabase.videoDao();

        String file = JsonParser.readJsonFromAssets(this, "ps5_games.json");
        ArrayList<Video> games = JsonParser.parseGameData(file, "ps5_games");
        processGameDataFromAsset(games);

        file = JsonParser.readJsonFromAssets(this, "xbox_series_games.json");
        games = JsonParser.parseGameData(file, "xbox_series_games");
        processGameDataFromAsset(games);

        file = JsonParser.readJsonFromAssets(this, "switch_games.json");
        games = JsonParser.parseGameData(file, "switch_games");
        processGameDataFromAsset(games);

        setContentView(R.layout.activity_main);
        editNameText = findViewById(R.id.editTextText);
        editTextTextPassword = findViewById(R.id.passwordText);
        View loginButton = findViewById(R.id.textView);
        View createAccountButton = findViewById(R.id.createAccountButton);

        loginButton.setOnClickListener(v -> {
            String username = editNameText.getText().toString().trim();
            String password = editTextTextPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            MainActivity.executorService.execute(() -> {
               User user = MainActivity.appDatabase.customerDao().getCustomerByUsername(username);

                if (user != null) {
                    boolean passwordValid = PasswordSaltGenerator.verifyPassword(password, user.getHashedPassword(), user.getSalt());

                    if (passwordValid) {
                        runOnUiThread(() -> {
                            Intent intent = new Intent(MainActivity.this, SearchResultActivity.class);
                            Toast.makeText(MainActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                            startActivity(intent);

                        });
                    }
                    else {
                        runOnUiThread(() -> Toast.makeText(MainActivity.this, "Login failed: Incorrect password", Toast.LENGTH_SHORT).show());
                    }
                }
                else {
                    runOnUiThread(() -> Toast.makeText(MainActivity.this, "Login failed: User not found", Toast.LENGTH_SHORT).show());
                }
            });
        });

        createAccountButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreateAccountPage.class);
            startActivity(intent);
        });
    }

    public void processGameDataFromAsset(ArrayList<Video> games) {
        MainActivity.executorService.execute(() -> {
            List<Video> gamesToInsert = new ArrayList<>();
            for (Video newGame : games) {
                Video existingGame = videoDao.getVideoGameBySku(newGame.getSku());

                if (existingGame == null) {
                    gamesToInsert.add(newGame);
                }
                else {
                    Log.d("MainActivity", "Duplicate game found (SKU: " + newGame.getSku() + "): " + newGame.getName());
                }
            }

            if (!gamesToInsert.isEmpty()) {
                videoDao.insertAll(gamesToInsert);
                runOnUiThread(() -> Toast.makeText(this, gamesToInsert.size() + " new games added successfully", Toast.LENGTH_SHORT).show());
            }
            else {
                runOnUiThread(() -> Toast.makeText(this, "No new games to add (all were duplicates)", Toast.LENGTH_SHORT).show());
            }
        });
    }

    public String readJsonFromAssets(Context context, String fileName) {
        String json;
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        }
        catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }}