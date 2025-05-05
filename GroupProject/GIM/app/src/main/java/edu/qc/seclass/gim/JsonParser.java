package edu.qc.seclass.gim;

import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

public class JsonParser {

    public static ArrayList<Video> parseGameData(String jsonString) {
        Log.d("JsonParser", "JSON: " + jsonString);
        ArrayList<Video> list = new ArrayList<>();
        if (jsonString != null) {
            try {
                JSONObject rootObject = new JSONObject(jsonString);
                JSONArray gamesArray = null;

                if (rootObject.has("switch_games")) {
                    gamesArray = rootObject.getJSONArray("switch_games");
                } else if (rootObject.has("ps5_games")) {
                    gamesArray = rootObject.getJSONArray("ps5_games");
                }
                else if (rootObject.has("xbox_series_games")) {
                    gamesArray = rootObject.getJSONArray("xbox_series_games");
                }

                if (gamesArray != null) {
                    for (int i = 0; i < gamesArray.length(); i++) {
                        Video game = new Video();
                        JSONObject jsonGameObject = gamesArray.getJSONObject(i);

                        // Use getString(), getDouble(), getInt() and handle exceptions
                        try {
                            game.setName(jsonGameObject.getString("name"));
                            game.setGenre(jsonGameObject.getString("genre"));
                            game.setSku(jsonGameObject.getString("sku"));
                            game.setBrand(jsonGameObject.getString("brand"));
                            game.setPrice(jsonGameObject.getDouble("price"));
                            game.setDescription(jsonGameObject.getString("description"));
                            game.setImage(jsonGameObject.getString("image"));
                            game.setStock(jsonGameObject.getInt("stock"));
                            game.setAgeRating(jsonGameObject.getString("ageRating"));
                            game.setMultiplayer(jsonGameObject.getString("multiplayer"));
                            game.setDifficulty(jsonGameObject.getString("difficulty"));
                            game.setAveragePlayLength(jsonGameObject.getString("averagePlayLength"));
                            game.setFormat(jsonGameObject.getString("format"));
                            game.setPlatform(jsonGameObject.getString("platform"));
                            game.setMultiplayer_type(jsonGameObject.getString("multiplayer_type"));
                            game.setEsrb_rating(jsonGameObject.getString("esrb_rating"));
                            game.setPublisher(jsonGameObject.getString("publisher"));
                            game.setDeveloper(jsonGameObject.getString("developer"));
                            game.setCondition(jsonGameObject.getString("condition"));
                            game.setEdition(jsonGameObject.getString("edition"));
                        } catch (JSONException e) {
                            Log.e("JsonParser", "Error parsing game object: " + e.getMessage());
                            // Handle the error:
                            // 1.  Skip this game and continue to the next:
                            continue;
                            // 2.  Or return null to indicate a parsing failure:
                            // return null;
                        }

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
