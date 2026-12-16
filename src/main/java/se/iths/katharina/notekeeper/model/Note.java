package se.iths.katharina.notekeeper.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "notes")
public class Note {
    @Id
    private String id;
    private String title;
    private String content;
    private Boolean archived;
    private Integer priority;

    public Note(String title) {
        this.title = title;
    }

    public Note() {
    }

    //region Getter

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public Boolean isArchived() {
        return archived;
    }

    public Integer getPriority() {
        return priority;
    }

    //endregion

    //region Setter

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    //endregion


    @Override
    public String toString() {
        return "Note{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", archived=" + archived +
                ", priority=" + priority +
                '}';
    }
}
