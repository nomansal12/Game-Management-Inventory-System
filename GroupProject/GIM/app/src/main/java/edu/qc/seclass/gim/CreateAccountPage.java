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
            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(CreateAccountPage.this, "Please enter both username and password", Toast.LENGTH_SHORT).show();
            } else if (newPassword.length() < 6) { // Example password strength check
                Toast.makeText(CreateAccountPage.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            } else {


                try {
                    // 1. Generate a random salt (as a Base64 encoded String)
                    String encodedSalt = PasswordSaltGenerator.generateSalt();

                    // 2. Hash the password with the salt
                    byte[] hashedPasswordBytes = PasswordSaltGenerator.hashPasswordWithSalt(newPassword, encodedSalt);
                    String encodedHashedPassword = Base64.getEncoder().encodeToString(hashedPasswordBytes);

                    System.out.println("Original Password: " + newPassword);
                    System.out.println("Generated Salt: " + encodedSalt);
                    System.out.println("Hashed Password (with Salt): " + encodedHashedPassword);

                    User newCustomer = new User(newUsername,  encodedHashedPassword, encodedSalt);

                    CustomerDatabase.databaseWriteExecutor.execute(() -> {  // Use the executor from MainActivity

                                userDao.insert(newCustomer);
                    });

                    //customerDao.insert(newCustomer); // Use the DAO's insert method


                    // --- Verification Example (Simulating Login) ---
                    //String enteredPassword = newPassword;
                  //  String storedSalt = encodedSalt; // In a real system, you'd retrieve this from storage
                  //  String storedHashedPassword = encodedHashedPassword; // Retrieved from storage

                  //  if (PasswordSaltGenerator.verifyPassword(enteredPassword, storedHashedPassword, storedSalt)) {
                   //     System.out.println("\nPassword verification successful!");
                   // } else {
                   //     System.out.println("\nPassword verification failed!");
                   // }

               } catch (NoSuchAlgorithmException e) {
              //      System.err.println("Error: SHA-256 algorithm not available.");
               //     e.printStackTrace();
                }
                //  Implement your account creation logic here (e.g., check if username exists, add to database)
                // For now, just show a success message
                Toast.makeText(CreateAccountPage.this, "Account created successfully! Username: " + newUsername, Toast.LENGTH_SHORT).show();
                finish(); //  Close the activity and go back.
            }
        });
    }
}
