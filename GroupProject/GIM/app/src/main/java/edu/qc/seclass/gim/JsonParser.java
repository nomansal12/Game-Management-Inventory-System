package edu.qc.seclass.gim;


import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;
import java.util.ArrayList;

public class JsonParser {


    public static ArrayList<Video> parseGameData(String jsonString) {

        Log.d("JsonParser", "JSON: " + jsonString); // Added "JsonParser" as the tag
        ArrayList<Video> list = new ArrayList<>();


        if (jsonString != null) {
            try {
                JSONObject rootObject = new JSONObject(jsonString);
                if (rootObject.has("switch_games")) {
                    JSONArray gamesArray = rootObject.getJSONArray("switch_games");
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


                        list.add(game);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
            return list;
    }
}