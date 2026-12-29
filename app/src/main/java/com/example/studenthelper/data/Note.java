package com.example.studenthelper.data;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
    tableName = "notes",
    foreignKeys = @ForeignKey(
        entity = Subject.class,
        parentColumns = "id",
        childColumns = "subjectId",
        onDelete = ForeignKey.SET_NULL
    ),
    indices = {@Index("subjectId")}
)
public class Note {

    @PrimaryKey(autoGenerate = true)
    private long id;

    private String title;
    private String content;
    private Long subjectId; // nullable
    private long dateCreated;

    public Note(String title, String content, Long subjectId, long dateCreated) {
        this.title = title;
        this.content = content;
        this.subjectId = subjectId;
        this.dateCreated = dateCreated;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public long getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(long dateCreated) {
        this.dateCreated = dateCreated;
    }
}
