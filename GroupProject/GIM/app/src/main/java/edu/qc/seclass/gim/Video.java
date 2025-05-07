package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Video")
public class Video extends Game {

    @ColumnInfo(name = "format")
    private String format;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "videoid")
    private long videoid;
    @ColumnInfo(name = "platform")
    private String platform;
    @ColumnInfo(name = "multiplayer_type")
    private String multiplayer_type;
    @ColumnInfo(name = "esrb_rating")
    private String esrb_rating;
    @ColumnInfo(name = "publisher")
    private String publisher;
    @ColumnInfo(name = "developer")
    private String developer;
    @ColumnInfo(name = "condition")
    private String condition;
    @ColumnInfo(name = "edition")
    private String edition;

    @Ignore
    public Video() {
        super();
    }

    public Video(String platform, String multiplayer_type, String esrb_rating, String publisher, String developer, String condition, String edition)
    {
        //super(sku, name,  brand, price, description,  image, stock,  genre, ageRating,  multiplayer,  difficulty, averagePlayLength) {

        this.format = format;
        this.platform = platform;
        this.multiplayer_type = multiplayer_type;
        this.esrb_rating = esrb_rating;
        this.publisher = publisher;
        this.developer = developer;
        this.condition = condition;
        this.edition = edition;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {

        this.format = format;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getMultiplayer_type() {
        return multiplayer_type;
    }

    public void setMultiplayer_type(String multiplayer_type) {
        this.multiplayer_type = multiplayer_type;
    }

    public String getEsrb_rating() {
        return esrb_rating;
    }

    public void setEsrb_rating(String esrb_rating) {
        this.esrb_rating = esrb_rating;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public long getVideoid() { // Corrected getter name
        return videoid;
    }

    public void setVideoid(long videoid) {
        this.videoid = videoid;
    }
}