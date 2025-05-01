package edu.qc.seclass.gim;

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
    private AppDatabase gameDatabase; // Assuming your database class is named AppDatabase
    private static final ExecutorService databaseExecutor = Executors.newSingleThreadExecutor();
    private GameDao gameDao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        // Initialize the EditText and Button by finding their IDs in the layout
        gameNameEditText = findViewById(R.id.gameNameEditText);
        addGameButton = findViewById(R.id.gameAddButton);

        // Initialize the Room database (do this only once per application lifecycle)
        // "game_database" is the database name
        gameDatabase = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "games_database")
                .fallbackToDestructiveMigration().build();




        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();

        // save the game to the database
        String file = JsonReader.readJsonFromAssets(this, "switch_games.json");

        ArrayList<Video> games = JsonParser.parseGameData(file);


        call(games);



    }

//    public void call(ArrayList<Game> games){
//        databaseExecutor.execute(() -> {
//            gameDao.insertAll(games);
//            this.runOnUiThread(() -> {
//                Toast.makeText(this, "Game added successfully", Toast.LENGTH_SHORT).show();
//            });
//        });
//    }

    public void call(ArrayList<Video> games) {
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
                    Log.d("MainActivity", "Duplicate game found (SKU: " + newGame.getSku() + "): " + newGame.getName());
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