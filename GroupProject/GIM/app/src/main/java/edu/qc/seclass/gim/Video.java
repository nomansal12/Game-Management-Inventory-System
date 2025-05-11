package edu.qc.seclass.gim;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Video extends Game {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "video_id")
    private long videoId;

    @ColumnInfo(name = "format")
    private String format;

    @ColumnInfo(name = "platform")
    private String platform;

    @ColumnInfo(name = "multiplayerType")
    private String multiplayerType;

    @ColumnInfo(name = "esrbRating")
    private String esrbRating;

    @ColumnInfo(name = "publisher")
    private String publisher;

    @ColumnInfo(name = "developer")
    private String developer;

    @ColumnInfo(name = "condition")
    private String condition;
    
    @ColumnInfo(name = "edition")
    private String edition;

    public Video(String sku, String name, String brand, double price, String description, String image, int stock, String genre, String ageRating, String multiplayer, String difficulty, String averagePlayLength, String format, String platform, String multiplayerType, String esrbRating, String publisher, String developer, String condition, String edition) {
        super(sku, name, brand, price, description, image, stock, genre, ageRating, multiplayer, difficulty, averagePlayLength);
        this.format = format;
        this.platform = platform;
        this.multiplayerType = multiplayerType;
        this.esrbRating = esrbRating;
        this.publisher = publisher;
        this.developer = developer;
        this.condition = condition;
        this.edition = edition;
    }

    public long getVideoId() { 
        return this.videoId; 
    }

    public void setVideoId(long videoId) { 
        this.videoId = videoId; 
    }

    public String getFormat() { 
        return this.format; 
    }

    public void setFormat(String format) { 
        this.format = format; 
    }

    public String getPlatform() { 
        return this.platform; 
    }

    public void setPlatform(String platform) { 
        this.platform = platform; 
    }

    public String getMultiplayerType() { 
        return this.multiplayerType; 
    }

    public void setMultiplayerType(String multiplayerType) { 
        this.multiplayerType = multiplayerType; 
    }

    public String getEsrbRating() { 
        return this.esrbRating; 
    }

    public void setEsrbRating(String esrbRating) { 
        this.esrbRating = esrbRating; 
    }

    public String getPublisher() { 
        return this.publisher; 
    }

    public void setPublisher(String publisher) { 
        this.publisher = publisher; 
    }

    public String getDeveloper() { 
        return this.developer; 
    }

    public void setDeveloper(String developer) { 
        this.developer = developer; 
    }

    public String getCondition() { 
        return this.condition; 
    }

    public void setCondition(String condition) { 
        this.condition = condition; 
    }

    public String getEdition() { 
        return this.edition; 
    }

    public void setEdition(String edition) { 
        this.edition = edition; 
    }
}
