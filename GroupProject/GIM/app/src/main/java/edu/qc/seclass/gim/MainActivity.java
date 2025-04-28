package edu.qc.seclass.gim;

//import static edu.qc.seclass.gim.R.id.view3;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        */

        Button lButton = (Button) findViewById(R.id.view3);
        lButton.setOnClickListener(buttonListener);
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
                loginUser.setUsername(login1);
                loginUser.setPassword(login2);
                if(loginUser.isUser()) {
                    Intent itemPageIntent = new Intent(getApplicationContext(), ItemPageActivity.class);
                    //itemPageIntent.putExtra(LOGIN_USER, loginUser);
                    startActivity(itemPageIntent);
                }
            }
        }
    };
}