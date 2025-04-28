package edu.qc.seclass.gim;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;



/*
public class AddGameActivity extends AppCompatActivity {

    private EditText gameNameEditText;

    private Button addGameButton;

    private GameDao gameDao;
    private AppDatabase gameDatabase; // Assuming your database class is named AppDatabase

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Assuming you have a layout file

        // Initialize the EditText and Button by finding their IDs in the layout
        gameNameEditText = findViewById(R.id.gameNameEditText);
        addGameButton = findViewById(R.id.addGameButton);

        // Initialize the Room database (do this only once per application lifecycle)

        // "game_database" is the database name

        gameDatabase = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "game_database").build();

        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();

        // Example: Button click listener to trigger the game insertion

        addGameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertNewGame();
            }
        });
    }
    private void insertNewGame() {
        // Get the text from the EditText
        String gameName = gameNameEditText.getText().toString().trim();



        // Execute the database insertion in a background thread
        insertGameIntoDatabase(gameName);
    }

    private void insertGameIntoDatabase(String name) {


        // Create a new Game object
        Game game = new Game(id, sku, name, brand, price, description, image, stock, genre, age_rating, multiplayer, difficulty, average_play_length);

        // newGame.setSku("GAME001");
        //game.setGameId(123);
        game.setName(name);
        // newGame.setGenre("RPG");
        // newGame.setAgeRating("Teen");
        // newGame.setMultiplayer("No");
        //  newGame.setDifficulty("Medium");
        // newGame.setAveragePlayLength("40 hours");


        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();

        // Insert the game on a background thread
        new Thread(() -> {
            // adds the game object to the database

            gameDao.insert(game);
            // Optionally, update the UI on the main thread after successful insertion
            runOnUiThread(() -> {
                Toast.makeText(AddGameActivity.this, "Game added successfully", Toast.LENGTH_SHORT).show();
              //  gameNameEditText.setText(name);
            });
        }).start();
    }
}*/