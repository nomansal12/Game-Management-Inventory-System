package edu.qc.seclass.gim;

import static androidx.room.ForeignKey.CASCADE;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "CardGame")
public class Card extends Game {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "card_id")
    private long cardId;

    @ColumnInfo(name = "card_type")
    private String card_type;
    
    @ColumnInfo(name = "size")
    private String size;

    public Card(String sku, String name, String brand, double price, String description, String image, int stock, String genre, String ageRating, String multiplayer, String difficulty, String averagePlayLength, String card_type, String size) {
        super(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer, difficulty, averagePlayLength);
        this.card_type = card_type;
        this.size = size;
    }

    public long getCardId() { return this.cardId; }

    public void setCardId(long cardId) { this.cardId = cardId; }

    public String getCard_type() { return this.card_type; }

    public void setCard_type(String card_type) { this.card_type = card_type; }

    public String getSize() { return this.size; }

    public void setSize(String size) { this.size = size; }
}
