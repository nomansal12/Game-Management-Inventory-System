package edu.qc.seclass.gim;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ItemPageActivity extends AppCompatActivity {
    private User loginUser;
    private EditText gameNameEditText;

    private Button addGameButton;

    private VideoDao videoDao;
    private AppDatabase gameDatabase; // Assuming your database class is named AppDatabase

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_item_page);
        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        */

        //Button lButton = (Button) findViewById(R.id.view3);
        //lButton.setOnClickListener(buttonListener);
        //Intent loginIntent = getIntent();

    }
}
