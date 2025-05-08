package edu.qc.seclass.gim;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class JsonParser {


    // Method to read the API key from the JSON file
    public static String readApiKeyFromJson() throws IOException {
        // 1. Get the InputStream to the JSON file.
        InputStream inputStream = JsonParser.class.getClassLoader().getResourceAsStream("assets/credentials.json");
        if (inputStream == null) {
            throw new IOException("credentials.json file not found!");
        }

        // 2. Use BufferedReader to read the file content
        StringBuilder jsonContent = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                jsonContent.append(line);
            }
        }

        Log.d("JSON_CONTENT", jsonContent.toString());

        // 3. Extract the API key from the JSON string.
        String apiKey = extractApiKey(jsonContent.toString());
        inputStream.close();
        return apiKey;
    }

    private static String extractApiKey(String jsonString) throws IOException {
        // A very basic JSON parser.  This will only work for simple JSON like {"apiKey":"YOUR_KEY"}.
        // For more complex JSON, use a proper library like Jackson.
        String keyName = "\"apiKey\":";
        int startIndex = jsonString.indexOf(keyName);
        if (startIndex == -1) {
            throw new IOException("apiKey not found in JSON");
        }
        startIndex += keyName.length();
        int endIndex = jsonString.indexOf("\"", startIndex);
        if (endIndex == -1) {
            throw new IOException("End of apiKey not found in JSON");
        }
        return jsonString.substring(startIndex, endIndex);
    }
    public static ArrayList<Video> parseGameData(String jsonString, String filename) {

        ArrayList<Video> list = new ArrayList<>();
        if (jsonString != null) {
            try {
                JSONObject rootObject = new JSONObject(jsonString);
                if (rootObject.has(filename)) {
                    JSONArray gamesArray = rootObject.getJSONArray(filename);
                    for (int i = 0; i < gamesArray.length(); i++) {
                        JSONObject jsonGameObject = gamesArray.getJSONObject(i);
                        String name = jsonGameObject.getString("name");
                        String genre = jsonGameObject.getString("genre");
                        String sku = jsonGameObject.getString("sku");
                        String brand = jsonGameObject.getString("brand");
                        double price = jsonGameObject.getDouble("price");
                        String description = jsonGameObject.getString("description");
                        String image = jsonGameObject.getString("image");
                        int stock = jsonGameObject.getInt("stock");
                        String ageRating = jsonGameObject.getString("ageRating");
                        String multiplayer = jsonGameObject.getString("multiplayer");
                        String difficulty = jsonGameObject.getString("difficulty");
                        String averagePlayLength = jsonGameObject.getString("averagePlayLength");
                        String format = jsonGameObject.getString("format");
                        String platform = jsonGameObject.getString("platform");
                        String multiplayer_type = jsonGameObject.getString("multiplayer_type");
                        String esrb_rating = jsonGameObject.getString("esrb_rating");
                        String publisher = jsonGameObject.getString("publisher");
                        String developer = jsonGameObject.getString("developer");
                        String condition = jsonGameObject.getString("condition");
                        String edition = jsonGameObject.getString("edition");
                        Video game = new Video(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer,
                                difficulty, averagePlayLength, format, platform, multiplayer_type, esrb_rating, publisher, developer, condition, edition);

                        list.add(game);
                    }
                }
            } catch (JSONException e) {
                Log.e("JsonParser", "Error parsing JSON: " + e.getMessage());
                e.printStackTrace();
                return null; // Return null on a higher-level JSONException
            }
        }
        return list;
    }
}
