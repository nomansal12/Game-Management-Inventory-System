package edu.qc.seclass.gim;

//import static edu.qc.seclass.gim.R.id.view3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class MainActivity extends AppCompatActivity {
    private User loginUser = new User();
    //public static final String LOGIN_USER = "user";
    private EditText gameNameEditText;
    private Button addGameButton;
    private GameDao gameDao;
    private AppDatabase gameDatabase; // Assuming your database class is named AppDatabase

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
        gameDatabase = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "game_database").build();

        // Get the GameDao instance
        gameDao = gameDatabase.gameDao();
/*
        // Example: Button click listener to trigger the game insertion
        addGameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertNewGame();
            }
        });
        */

        Button lButton = (Button) findViewById(R.id.view3);
        lButton.setOnClickListener(buttonListener);
        addGameButton.setOnClickListener(buttonListener);
    }

    private void insertNewGame() {
        // Get the text from the EditText
        String gameName = gameNameEditText.getText().toString().trim();

        // Execute the database insertion in a background thread
        insertGameIntoDatabase(gameName);
    }

    private void insertGameIntoDatabase(String name) {
        // Create a new Game object
        //the Game constructor was never defined, so im hardcoding it here
       // Game game = new Game(1,"GAME001",name,"Game Co",50.00,"This is a test",null,10,"RPG","Teen","No","Medium","40 hours");


        // Create a new Game object
        Game game = new Game();

        game.setName(name);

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
            gameDao.insert(game);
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
            int addGameID = R.id.gameAddButton;
            int buttonID = v.getId();
            // do something when the button is clicked
            // Yes we will handle click here but which button clicked??? We don't know
            if (buttonID == loginID) {
                EditText username = (EditText) findViewById(R.id.editTextText);
                EditText password = (EditText) findViewById(R.id.editTextTextPassword);
                String login1 = username.getText().toString();
                String login2 = password.getText().toString();
                loginUser.setUsername(login1);
                loginUser.setPassword(login2);
                if(loginUser.isUser()) {
                    Intent itemPageIntent = new Intent(MainActivity.this, ItemPageActivity.class);
                    //itemPageIntent.putExtra(LOGIN_USER, loginUser);
                    startActivity(itemPageIntent);
                }
            } else if (buttonID == addGameID) {
                insertNewGame();
            }
        }
    };
}