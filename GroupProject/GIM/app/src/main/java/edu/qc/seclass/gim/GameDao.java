package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface GameDao {

    @Insert
    void insert(Game game);

    @Update
    void update(Game game);

    @Delete
    void delete(Game game);

    @Query("SELECT * FROM Game")
    List<Game> getAllGames();

    @Query("SELECT * FROM Game WHERE sku = :sku")
    Game getGameBySku(String sku);

    @Query("SELECT * FROM Game WHERE name LIKE :name")
    List<Game> getGamesByName(String name);

    @Query("SELECT * FROM Game WHERE genre = :genre")
    List<Game> getGamesByGenre(String genre);

    @Query("SELECT * FROM Game WHERE ageRating = :ageRating")
    List<Game> getGamesByAgeRating(String ageRating);

    @Query("SELECT * FROM Game WHERE multiplayer = :multiplayer")
    List<Game> getGamesByMultiplayer(String multiplayer);

    @Query("SELECT * FROM Game WHERE difficulty = :difficulty")
    List<Game> getGamesByDifficulty(String difficulty);

    @Query("SELECT * FROM Game WHERE averagePlayLength = :averagePlayLength")
    List<Game> getGamesByAveragePlayLength(String averagePlayLength);

    @Query("SELECT * FROM Game ORDER BY name ASC")
    List<Game> getAllGamesOrderedByName();

    @Query("SELECT COUNT(*) FROM Game")
    int getGameCount();

    // If needed to add more
     @Query("SELECT * FROM Game WHERE genre = :genre AND ageRating = :ageRating")
     List<Game> findGamesByGenreAndAgeRating(String genre, String ageRating);
}