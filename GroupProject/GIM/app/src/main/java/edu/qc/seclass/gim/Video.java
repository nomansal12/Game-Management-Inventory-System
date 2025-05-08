package edu.qc.seclass.gim;

import static androidx.room.ForeignKey.CASCADE;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "VideoGame")
public class Video extends Game {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "video_id")
    private long videoId;

    @ColumnInfo(name = "format")
    private String format;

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

    public Video(String sku, String name, String brand, double price, String description, String image, int stock, String genre, String ageRating, String multiplayer, String difficulty, String averagePlayLength, String format, String platform, String multiplayer_type, String esrb_rating, String publisher, String developer, String condition, String edition) {
        super(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer, difficulty, averagePlayLength);
        this.format = format;
        this.platform = platform;
        this.multiplayer_type = multiplayer_type;
        this.esrb_rating = esrb_rating;
        this.publisher = publisher;
        this.developer = developer;
        this.condition = condition;
        this.edition = edition;
    }

    public long getVideoId() { return this.videoId; }

    public void setVideoId(long videoId) { this.videoId = videoId; }

    public String getFormat() { return this.format; }

    public void setFormat(String format) { this.format = format; }

    public String getPlatform() { return this.platform; }

    public void setPlatform(String platform) { this.platform = platform; }

    public String getMultiplayer_type() { return this.multiplayer_type; }

    public void setMultiplayer_type(String multiplayer_type) { this.multiplayer_type = multiplayer_type; }

    public String getEsrb_rating() { return this.esrb_rating; }

    public void setEsrb_rating(String esrb_rating) { this.esrb_rating = esrb_rating; }

    public String getPublisher() { return this.publisher; }

    public void setPublisher(String publisher) { this.publisher = publisher; }

    public String getDeveloper() { return this.developer; }

    public void setDeveloper(String developer) { this.developer = developer; }

    public String getCondition() { return this.condition; }

    public void setCondition(String condition) { this.condition = condition; }

    public String getEdition() { return this.edition; }

    public void setEdition(String edition) { this.edition = edition; }
}
