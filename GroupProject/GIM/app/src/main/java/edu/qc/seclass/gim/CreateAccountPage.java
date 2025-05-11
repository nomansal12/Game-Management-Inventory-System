package edu.qc.seclass.gim;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Base64;


public class CreateAccountPage extends AppCompatActivity {

    private EditText newUsernameEditText;
    private EditText newPasswordEditText;
    private CustomerDao customerDao;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        customerDao = MainActivity.appDatabase.customerDao();

        setContentView(R.layout.activity_create_account_page);
        newUsernameEditText = findViewById(R.id.newUsernameEditText);
        newPasswordEditText = findViewById(R.id.newPasswordEditText);
        Button createAccountButton = findViewById(R.id.createAccountButton);

        createAccountButton.setOnClickListener(view -> {
            String newUsername = newUsernameEditText.getText().toString().trim();
            String newPassword = newPasswordEditText.getText().toString().trim();

            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(CreateAccountPage.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
            }
            else if (newPassword.length() < 6) {
                Toast.makeText(CreateAccountPage.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            }
            else {
                String encodedSalt = PasswordSaltGenerator.generateSalt();
                String hashedPassword = Base64.getEncoder().encodeToString(PasswordSaltGenerator.hashPasswordWithSalt(newPassword, encodedSalt));

                Customer newCustomer = new Customer(newUsername, hashedPassword, encodedSalt);
                MainActivity.executorService.execute(() -> customerDao.insert(newCustomer));
                Toast.makeText(CreateAccountPage.this, "Account created successfully! Username: " + newUsername, Toast.LENGTH_SHORT).show();
                CreateAccountPage.this.finish(); //  Close the activity and go back.
            }
        });
    }
}
