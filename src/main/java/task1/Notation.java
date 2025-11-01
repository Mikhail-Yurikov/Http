package task1;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Notation {
    String id;
    String text;
    String type;
    String user;
    Integer upvotes;

    public Notation(@JsonProperty("id") String id,
                    @JsonProperty("text") String text,
                    @JsonProperty("type") String type,
                    @JsonProperty("user") String user,
                    @JsonProperty("upvotes") Integer upvotes) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.user = user;
        this.upvotes = upvotes;
    }


    public Integer getUpvotes() {
        return upvotes;
    }

    @Override
    public String toString() {
        return "Notation{" +
                "id='" + id + '\'' +
                ", text='" + text + '\'' +
                ", type='" + type + '\'' +
                ", user='" + user + '\'' +
                ", upvotes='" + upvotes + '\'' +
                '}';
    }
}
