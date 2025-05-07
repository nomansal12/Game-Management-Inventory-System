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
    void insertAll(List<Video> games);

    @Update
    void update(Video game);

    @Delete
    void delete(Video game);

    @Query("SELECT * FROM Video")
    List<Video> getAllGames();

    @Query("SELECT * FROM Video WHERE name LIKE '%' || :name || '%'")
    List<Video> getGamesContainingName(String name);


    @Query("SELECT * FROM Video WHERE sku = :sku")
    Video getGameBySku(String sku);

    @Query("SELECT * FROM Video WHERE videoid = :id")
    Video getGameById(long id);
    @Query("SELECT * FROM Video WHERE name LIKE :name")
    List<Video> getGamesByName(String name);

    @Query("SELECT * FROM Video WHERE genre = :genre")
    List<Video> getGamesByGenre(String genre);

    @Query("SELECT * FROM Video WHERE ageRating = :ageRating")
    List<Video> getGamesByAgeRating(String ageRating);

    @Query("SELECT * FROM Video WHERE multiplayer = :multiplayer")
    List<Video> getGamesByMultiplayer(String multiplayer);

    @Query("SELECT * FROM Video WHERE platform = :platform")
    List<Video> getGamesByPlatform(String platform);


    @Query("SELECT * FROM Video WHERE difficulty = :difficulty")
    List<Video> getGamesByDifficulty(String difficulty);

    @Query("SELECT * FROM Video WHERE averagePlayLength = :averagePlayLength")
    List<Video> getGamesByAveragePlayLength(String averagePlayLength);

    @Query("SELECT * FROM Video ORDER BY name ASC")
    List<Video> getAllGamesOrderedByName();

    @Query("SELECT COUNT(*) FROM Video")
    int getGameCount();

    // If needed to add more
     @Query("SELECT * FROM Video WHERE genre = :genre AND ageRating = :ageRating")
     List<Video> findGamesByGenreAndAgeRating(String genre, String ageRating);
}