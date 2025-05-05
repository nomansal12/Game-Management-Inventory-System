package edu.qc.seclass.gim; // Replace with your actual package name

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginSuccessful extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test_page); // Use the name of your XML layout file here

        // Optional: Get data from the intent
        String message = getIntent().getStringExtra("EXTRA_MESSAGE"); // Example of getting a message
        if (message != null) {
            TextView messageTextView = findViewById(R.id.login_success_message); // Replace with the actual ID if different
            messageTextView.setText(message);
        }
        // You can add more code here to initialize other views or perform actions
    }
}
