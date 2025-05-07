package edu.qc.seclass.gim;


import static edu.qc.seclass.gim.MainActivity.customerDatabase;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.security.NoSuchAlgorithmException;
import java.util.Base64;


public class CreateAccountPage extends AppCompatActivity {

    private EditText newUsernameEditText;
    private EditText newPasswordEditText;
    private Button createAccountButton;


    private UserDao userDao;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account_page); //  Create activity_create_account_page.xml


        //check if customerDatabase is null
        if(MainActivity.getCustomerDatabase() == null){
            Toast.makeText(CreateAccountPage.this, "Failed to retrieve database instance", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        // Get the DAO from the database instance
        userDao = MainActivity.getCustomerDatabase().userDao();


        // Initialize UI elements

        newUsernameEditText = findViewById(R.id.newUsernameEditText); //  Add these to activity_create_account_page.xml
        newPasswordEditText = findViewById(R.id.newPasswordEditText);
        createAccountButton = findViewById(R.id.createAccountButton);

        createAccountButton.setOnClickListener(view -> {
            String newUsername = newUsernameEditText.getText().toString().trim();
            String newPassword = newPasswordEditText.getText().toString().trim();

            // Perform input validation
            // Perform input validation
            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(CreateAccountPage.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
            } else if (newPassword.length() < 6) { // Example password strength check
                Toast.makeText(CreateAccountPage.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            } else {
                CustomerDatabase.databaseWriteExecutor.execute(() -> {
                    // Check if the username already exists
                    User existingUser = userDao.getUserByUsername(newUsername);

                    if (existingUser != null) {
                        // Username already exists, show an error message on the main thread
                        runOnUiThread(() -> {
                            Toast.makeText(CreateAccountPage.this, "Username already exists. Please choose a different one.", Toast.LENGTH_SHORT).show();
                        });
                    } else {
                        // Username is unique, proceed with account creation
                        try {
                            // 1. Generate a random salt (as a Base64 encoded String)
                            String encodedSalt = PasswordSaltGenerator.generateSalt();

                            // 2. Hash the password with the salt
                            byte[] hashedPasswordBytes = PasswordSaltGenerator.hashPasswordWithSalt(newPassword, encodedSalt);
                            String encodedHashedPassword = Base64.getEncoder().encodeToString(hashedPasswordBytes);

                            User newUser = new User(newUsername, encodedHashedPassword, encodedSalt);
                            userDao.insert(newUser);

                            // Show a success message on the main thread
                            runOnUiThread(() -> {
                                Toast.makeText(CreateAccountPage.this, "Account created successfully! Username: " + newUsername, Toast.LENGTH_SHORT).show();
                                finish(); // Close the activity and go back.
                            });

                        } catch (NoSuchAlgorithmException e) {
                            System.err.println("Error: SHA-256 algorithm not available.");
                            e.printStackTrace();
                            runOnUiThread(() -> {
                                Toast.makeText(CreateAccountPage.this, "Account creation failed due to a system error.", Toast.LENGTH_SHORT).show();
                            });
                        }
                    }
                });
            }
        });
    }
}
