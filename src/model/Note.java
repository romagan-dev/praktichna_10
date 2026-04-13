package model;

public class Note {
    private int id;
    private String title;
    private String content;
    private int ownerId;

    public Note(int id, String title, String content, int ownerId) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.ownerId = ownerId;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public int getOwnerId() { return ownerId; }
    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    @Override
    public String toString() {
        return "Note{id=" + id + ", title='" + title + "', ownerId=" + ownerId + "}";
    }
}
