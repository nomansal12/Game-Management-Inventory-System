package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface VideoDao {

    @Insert
    long[] insertAll(List<Video> games);

    @Insert
    long insert(Video game);

    @Update
    void update(Video game);

    @Delete
    void delete(Video game);

    @Query("SELECT * FROM VideoGame")
    List<Video> getAllVideoGames();

    @Query("SELECT * FROM VideoGame WHERE video_id = :id")
    Video getGameById(long id);

    @Query("SELECT * FROM VideoGame WHERE name LIKE '%' || :name || '%'")
    List<Video> getVideoGamesContainingName(String name);

    @Query("SELECT * FROM VideoGame WHERE sku = :sku")
    Video getVideoGameBySku(String sku);

    @Query("SELECT * FROM VideoGame WHERE name LIKE :name")
    List<Video> getVideoGamesByName(String name);

    @Query("SELECT * FROM VideoGame WHERE genre = :genre")
    List<Video> getVideoGamesByGenre(String genre);

    @Query("SELECT * FROM VideoGame WHERE age_rating = :ageRating")
    List<Video> getVideoGamesByAgeRating(String ageRating);

    @Query("SELECT * FROM VideoGame WHERE multiplayer = :multiplayer")
    List<Video> getVideoGamesByMultiplayer(String multiplayer);

    @Query("SELECT * FROM VideoGame WHERE difficulty = :difficulty")
    List<Video> getVideoGamesByDifficulty(String difficulty);

    @Query("SELECT * FROM VideoGame WHERE average_Play_Length = :averagePlayLength")
    List<Video> getVideoGamesByAveragePlayLength(String averagePlayLength);

    @Query("SELECT * FROM VideoGame ORDER BY name ASC")
    List<Video> getAllVideoGamesOrderedByName();

    @Query("SELECT COUNT(*) FROM VideoGame")
    int getVideoGameCount();

    // If needed to add more
     @Query("SELECT * FROM VideoGame WHERE genre = :genre AND age_rating = :ageRating")
     List<Video> findVideoGamesByGenreAndAgeRating(String genre, String ageRating);
}
