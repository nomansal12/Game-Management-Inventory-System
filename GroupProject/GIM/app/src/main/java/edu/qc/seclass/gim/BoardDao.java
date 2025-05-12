package edu.qc.seclass.gim;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BoardDao {

    @Insert
    long[] insertAll(List<Board> games);

    @Insert
    long insert(Board game);

    @Update
    void update(Board game);

    @Delete
    void delete(Board game);

    @Query("SELECT * FROM Board")
    List<Board> getAllBoardGames();

    @Query("SELECT * FROM Board WHERE board_id = :id")
    Board getBoardGameById(long id);

    @Query("SELECT * FROM Board WHERE name LIKE '%' || :name || '%'")
    List<Board> getBoardGamesContainingName(String name);

    @Query("SELECT * FROM Board WHERE sku = :sku")
    Board getBoardGameBySku(String sku);

    @Query("SELECT * FROM Board WHERE name LIKE :name")
    List<Board> getBoardGamesByName(String name);

    @Query("SELECT * FROM Board WHERE genre = :genre")
    List<Board> getBoardGamesByGenre(String genre);

    @Query("SELECT * FROM Board WHERE age_rating = :ageRating")
    List<Board> getBoardGamesByAgeRating(String ageRating);

    @Query("SELECT * FROM Board WHERE multiplayer = :multiplayer")
    List<Board> getBoardGamesByMultiplayer(String multiplayer);

    @Query("SELECT * FROM Board WHERE difficulty = :difficulty")
    List<Board> getBoardGamesByDifficulty(String difficulty);

    @Query("SELECT * FROM Board WHERE average_Play_Length = :averagePlayLength")
    List<Board> getBoardGamesByAveragePlayLength(String averagePlayLength);

    @Query("SELECT * FROM Board ORDER BY name ASC")
    List<Board> getAllBoardGamesOrderedByName();

    @Query("SELECT COUNT(*) FROM Board")
    int getBoardGameCount();

     @Query("SELECT * FROM Board WHERE genre = :genre AND age_rating = :ageRating")
     List<Board> findBoardGamesByGenreAndAgeRating(String genre, String ageRating);
}
