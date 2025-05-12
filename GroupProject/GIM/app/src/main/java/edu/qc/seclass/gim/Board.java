package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Board extends Game {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "board_id")
    private long boardId;

    @ColumnInfo(name = "mechanics")
    private String mechanics;

    @ColumnInfo(name = "subdomain")
    private String subdomain;

    @ColumnInfo(name = "skillset")
    private String skillset;

    public Board(String sku, String name, String brand, double price, String description, String image, int stock, String genre, String ageRating,
                 String multiplayer, String difficulty, String averagePlayLength, String mechanics, String subdomain, String skillset) {
        super(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer, difficulty, averagePlayLength);
        this.mechanics = mechanics;
        this.subdomain = subdomain;
        this.skillset = skillset;
    }

    public long getBoardId() { 
        return this.boardId; 
    }

    public void setBoardId(long boardId) { 
        this.boardId = boardId; 
    }

    public String getMechanics() { 
        return this.mechanics; 
    }

    public void setMechanics(String mechanics) { 
        this.mechanics = mechanics; 
    }

    public String getSubdomain() { 
        return this.subdomain; 
    }

    public void setSubdomain(String subdomain) { 
        this.subdomain = subdomain; 
    }

    public String getSkillset() { 
        return this.skillset; 
    }

    public void setSkillset(String skillset) { 
        this.skillset = skillset; 
    }
}
