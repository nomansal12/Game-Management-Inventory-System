package edu.qc.seclass.gim;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public class PasswordSaltGenerator {

    public static String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    public static byte[] hashPasswordWithSalt(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] saltBytes = Base64.getDecoder().decode(salt); // Decode the Base64 string back to byte[]
            md.update(saltBytes);
            return md.digest(password.getBytes(StandardCharsets.UTF_8));
        }
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean verifyPassword(String enteredPassword, String storedHash, String salt) {
        try {
            byte[] hashedEnteredPasswordBytes = hashPasswordWithSalt(enteredPassword, salt);
            byte[] storedHashBytes = Base64.getDecoder().decode(storedHash); // Decode the stored hash
            return Arrays.equals(hashedEnteredPasswordBytes, storedHashBytes);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false; // Handle potential Base64 decoding errors
        }
    }

}