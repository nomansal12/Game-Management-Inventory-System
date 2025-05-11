package edu.qc.seclass.gim;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoginSuccessful extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test_page);

        String message = getIntent().getStringExtra("EXTRA_MESSAGE");
        if (message != null) {
            TextView messageTextView = findViewById(R.id.login_success_message);
            messageTextView.setText(message);
        }
    }
}
