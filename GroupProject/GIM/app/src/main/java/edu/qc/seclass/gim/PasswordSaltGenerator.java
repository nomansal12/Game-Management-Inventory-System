package edu.qc.seclass.gim;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public class PasswordSaltGenerator {


    // Generates a random salt
    public static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16]; // You can adjust the salt length (e.g., 16 bytes = 128 bits is common)
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    // Hashes the password using SHA-256 and the provided salt
    public static byte[] hashPasswordWithSalt(String password, String salt) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] saltBytes = Base64.getDecoder().decode(salt); // Decode the Base64 string back to byte[]
        md.update(saltBytes);
        return md.digest(password.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean verifyPassword(String enteredPassword, String storedHash, String salt) {
        try {
            byte[] hashedEnteredPasswordBytes = hashPasswordWithSalt(enteredPassword, salt);
            byte[] storedHashBytes = Base64.getDecoder().decode(storedHash); // Decode the stored hash

            return Arrays.equals(hashedEnteredPasswordBytes, storedHashBytes);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return false; // Handle the exception appropriately
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false; // Handle potential Base64 decoding errors
        }
    }

}