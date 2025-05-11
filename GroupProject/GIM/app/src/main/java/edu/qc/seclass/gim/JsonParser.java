package edu.qc.seclass.gim;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class JsonParser {

    public static String readJsonFromAssets(Context context, String fileName) {
        String json = null;
        try {
            InputStream is = context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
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

            }
        }
        return list;
    }
}