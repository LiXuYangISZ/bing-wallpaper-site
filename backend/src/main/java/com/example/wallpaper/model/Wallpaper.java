package com.example.wallpaper.model;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "wallpapers", uniqueConstraints = {
        @UniqueConstraint(name = "uk_wallpaper_date", columnNames = "wallpaper_date"),
        @UniqueConstraint(name = "uk_wallpaper_image_id", columnNames = "image_id")
})
public class Wallpaper {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "wallpaper_date", nullable = false) private LocalDate wallpaperDate;
    @Column(name = "image_id", nullable = false, length = 120) private String imageId;
    @Column(nullable = false, length = 500) private String title;
    @Column(length = 1000) private String copyright;
    @Column(name = "thumbnail_url", nullable = false, length = 1000) private String thumbnailUrl;
    @Column(name = "image_4k_url", nullable = false, length = 1000) private String image4kUrl;
    @Column(name = "source_url", length = 1000) private String sourceUrl;
    @Column(nullable = false) private Instant createdAt;
    @Column(nullable = false) private Instant updatedAt;

    public Wallpaper() {}
    @PrePersist void beforeInsert() { Instant now = Instant.now(); createdAt = now; updatedAt = now; }
    @PreUpdate void beforeUpdate() { updatedAt = Instant.now(); }
    public Long getId() { return id; }
    public LocalDate getWallpaperDate() { return wallpaperDate; }
    public void setWallpaperDate(LocalDate v) { wallpaperDate = v; }
    public String getImageId() { return imageId; }
    public void setImageId(String v) { imageId = v; }
    public String getTitle() { return title; }
    public void setTitle(String v) { title = v; }
    public String getCopyright() { return copyright; }
    public void setCopyright(String v) { copyright = v; }
    public String getThumbnailUrl() { return thumbnailUrl; }
    public void setThumbnailUrl(String v) { thumbnailUrl = v; }
    public String getImage4kUrl() { return image4kUrl; }
    public void setImage4kUrl(String v) { image4kUrl = v; }
    public String getSourceUrl() { return sourceUrl; }
    public void setSourceUrl(String v) { sourceUrl = v; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
