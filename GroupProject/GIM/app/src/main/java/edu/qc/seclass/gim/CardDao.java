package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CardDao {

    @Insert
    long[] insertAll(List<Card> games);

    @Insert
    long insert(Card game);

    @Update
    void update(Card game);

    @Delete
    void delete(Card game);

    @Query("SELECT * FROM Card")
    List<Card> getAllCardGames();

    @Query("SELECT * FROM Card WHERE card_id = :id")
    Card getCardGameById(long id);

    @Query("SELECT * FROM Card WHERE name LIKE '%' || :name || '%'")
    List<Card> getCardGamesContainingName(String name);

    @Query("SELECT * FROM Card WHERE sku = :sku")
    Card getCardGameBySku(String sku);

    @Query("SELECT * FROM Card WHERE name LIKE :name")
    List<Card> getCardGamesByName(String name);

    @Query("SELECT * FROM Card WHERE genre = :genre")
    List<Card> getCardGamesByGenre(String genre);

    @Query("SELECT * FROM Card WHERE age_rating = :ageRating")
    List<Card> getCardGamesByAgeRating(String ageRating);

    @Query("SELECT * FROM Card WHERE multiplayer = :multiplayer")
    List<Card> getCardGamesByMultiplayer(String multiplayer);

    @Query("SELECT * FROM Card WHERE difficulty = :difficulty")
    List<Card> getCardGamesByDifficulty(String difficulty);

    @Query("SELECT * FROM Card WHERE average_Play_Length = :averagePlayLength")
    List<Card> getCardGamesByAveragePlayLength(String averagePlayLength);

    @Query("SELECT * FROM Card ORDER BY name ASC")
    List<Card> getAllCardGamesOrderedByName();

    @Query("SELECT COUNT(*) FROM Card")
    int getCardGameCount();

     @Query("SELECT * FROM Card WHERE genre = :genre AND age_rating = :ageRating")
     List<Card> findCardGamesByGenreAndAgeRating(String genre, String ageRating);
}
