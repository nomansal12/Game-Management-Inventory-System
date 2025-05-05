package edu.qc.seclass.gim;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;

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
                        Video game = new Video();
                        JSONObject jsonGameObject = gamesArray.getJSONObject(i);

                        String name = jsonGameObject.getString("name");
                        game.setName(name);

                        String genre = jsonGameObject.getString("genre");
                        game.setGenre(genre);

                        String sku = jsonGameObject.getString("sku");
                        game.setSku(sku);

                        String brand = jsonGameObject.getString("brand");
                        game.setBrand(brand);

                        double price = jsonGameObject.getDouble("price");
                        game.setPrice(price);

                        String description = jsonGameObject.getString("description");
                        game.setDescription(description);


                        String image = jsonGameObject.getString("image");
                        game.setImage(image);

                        int stock = jsonGameObject.getInt("stock");
                        game.setStock(stock);

                        String ageRating = jsonGameObject.getString("ageRating");
                        game.setAgeRating(ageRating);

                        String multiplayer = jsonGameObject.getString("multiplayer");
                        game.setMultiplayer(multiplayer);

                        String difficulty = jsonGameObject.getString("difficulty");
                        game.setDifficulty(difficulty);

                        String averagePlayLength = jsonGameObject.getString("averagePlayLength");
                        game.setAveragePlayLength(averagePlayLength);

                        String format = jsonGameObject.getString("format");
                        game.setFormat(format);

                        String platform = jsonGameObject.getString("platform");
                        game.setPlatform(platform);

                        String multiplayer_type = jsonGameObject.getString("multiplayer_type");
                        game.setMultiplayer_type(multiplayer_type);

                        String esrb_rating = jsonGameObject.getString("esrb_rating");
                        game.setEsrb_rating(esrb_rating);

                        String publisher = jsonGameObject.getString("publisher");
                        game.setPublisher(publisher);

                        String developer = jsonGameObject.getString("developer");
                        game.setDeveloper(developer);

                        String condition = jsonGameObject.getString("condition");
                        game.setCondition(condition);

                        String edition = jsonGameObject.getString("edition");
                        game.setEdition(edition);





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
