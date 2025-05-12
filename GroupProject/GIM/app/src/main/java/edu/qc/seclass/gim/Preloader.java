package edu.qc.seclass.gim;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Preloader {
    private Context context;
    private VideoDao videoDao;
    private CardDao cardDao;
    private BoardDao boardDao;

    public Preloader(Context context, VideoDao videoDao, CardDao cardDao, BoardDao boardDao) {
         this.context = context;
         this.videoDao = videoDao;
         this.cardDao = cardDao;
         this.boardDao = boardDao;
    }

    public String readJsonFromAssets(String fileName) {
        try {
            InputStream is = this.context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);
            return json;
        }
        catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public ArrayList<Video> videoGameData() {
        String gameFile = readJsonFromAssets("video_games.json");
        ArrayList<Video> list = new ArrayList<>();

        if (gameFile != null) {
            try {
                JSONObject rootObject = new JSONObject(gameFile);

                if (rootObject.has("video_games")) {
                    JSONArray gamesArray = rootObject.getJSONArray("video_games");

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
                        String multiplayerType = jsonGameObject.getString("multiplayerType");
                        String esrbRating = jsonGameObject.getString("esrbRating");
                        String publisher = jsonGameObject.getString("publisher");
                        String developer = jsonGameObject.getString("developer");
                        String condition = jsonGameObject.getString("condition");
                        String edition = jsonGameObject.getString("edition");
                        Video game = new Video(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer,
                                difficulty, averagePlayLength, format, platform, multiplayerType, esrbRating, publisher, developer, condition, edition);
                        list.add(game);
                    }
                }
            }
            catch (JSONException e) {
                Log.e("JsonParser", "Error parsing JSON: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return list;
    }

    public ArrayList<Board> boardGameData() {
        String gameFile = readJsonFromAssets("board_games.json");
        ArrayList<Board> list = new ArrayList<>();

        if (gameFile != null) {
            try {
                JSONObject rootObject = new JSONObject(gameFile);

                if (rootObject.has("board_games")) {
                    JSONArray gamesArray = rootObject.getJSONArray("board_games");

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
                        String mechanics = jsonGameObject.getString("mechanics");
                        String subdomain = jsonGameObject.getString("subdomain");
                        String skillset = jsonGameObject.getString("skillset");

                        Board game = new Board(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer,
                                difficulty, averagePlayLength, mechanics, subdomain, skillset);
                        list.add(game);
                    }
                }
            }
            catch (JSONException e) {
                Log.e("JsonParser", "Error parsing JSON: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return list;
    }

    public ArrayList<Card> cardGameData() {
        String gameFile = readJsonFromAssets("card_games.json");
        ArrayList<Card> list = new ArrayList<>();

        if (gameFile != null) {
            try {
                JSONObject rootObject = new JSONObject(gameFile);

                if (rootObject.has("card_games")) {
                    JSONArray gamesArray = rootObject.getJSONArray("card_games");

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
                        String cardType = jsonGameObject.getString("cardType");
                        String size = jsonGameObject.getString("size");

                        Card game = new Card(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer,
                                difficulty, averagePlayLength, cardType, size);
                        list.add(game);
                    }
                }
            }
            catch (JSONException e) {
                Log.e("JsonParser", "Error parsing JSON: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return list;
    }

    public void preloadDatabase() {
        MainActivity.executorService.execute(() -> {
            List<Video> videoGames = new ArrayList<Video>();
            List<Card> cardGames = new ArrayList<Card>();
            List<Board> boardGames = new ArrayList<Board>();

            for (Video newVideoGame : videoGameData()) {
                Video existingGame = this.videoDao.getVideoGameBySku(newVideoGame.getSku());

                if (existingGame == null) {
                    videoGames.add(newVideoGame);
                }
                else {
                    Log.d("MainActivity", "Duplicate video game found (SKU: " + newVideoGame.getSku() + "): " + newVideoGame.getName());
                }
            }

            for (Card newCardGame : cardGameData()) {
                Card existingGame = this.cardDao.getCardGameBySku(newCardGame.getSku());

                if (existingGame == null) {
                    cardGames.add(newCardGame);
                }
                else {
                    Log.d("MainActivity", "Duplicate card game found (SKU: " + newCardGame.getSku() + "): " + newCardGame.getName());
                }
            }

            for (Board newBoardGame : boardGameData()) {
                Board existingGame = this.boardDao.getBoardGameBySku(newBoardGame.getSku());

                if (existingGame == null) {
                    boardGames.add(newBoardGame);
                }
                else {
                    Log.d("MainActivity", "Duplicate board game found (SKU: " + newBoardGame.getSku() + "): " + newBoardGame.getName());
                }
            }

            if (!videoGames.isEmpty()) {
                this.videoDao.insertAll(videoGames);
            }

            if (!cardGames.isEmpty()) {
                this.cardDao.insertAll(cardGames);
            }

            if (!boardGames.isEmpty()) {
                this.boardDao.insertAll(boardGames);
            }
        });
    }
}