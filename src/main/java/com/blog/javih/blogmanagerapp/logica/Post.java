package com.blog.javih.blogmanagerapp.logica;

import java.util.List;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 *
 * @author JaviH
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Post {

    @JsonProperty("_id")
    private String id;
    private String title;
    private String content;
    private String coverImage;
    private List<String> tags;
    private String author;
    private LocalDateTime createdAt;
    private boolean destacado;

    public Post() {

    }

    public Post(String id, String title, String content, String coverImage, List<String> tags, String author, LocalDateTime createdAt, boolean destacado) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.coverImage = coverImage;
        this.tags = tags;
        this.author = author;
        this.createdAt = createdAt;
        this.destacado = destacado;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isDestacado() {
        return destacado;
    }

    public void setDestacado(boolean destacado) {
        this.destacado = destacado;
    }

    @Override
    public String toString() {
        return "Post{" + "id=" + id + ", title=" + title + ", content=" + content + ", coverImage=" + coverImage + ", tags=" + tags + ", author=" + author + ", createdAt=" + createdAt + ", destacado=" + destacado + '}';
    }

}
