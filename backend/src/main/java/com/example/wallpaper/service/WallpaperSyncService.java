package com.example.wallpaper.service;

import com.example.wallpaper.config.WallpaperProperties;
import com.example.wallpaper.model.Wallpaper;
import com.example.wallpaper.repository.WallpaperRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
public class WallpaperSyncService {
    private static final Logger log = LoggerFactory.getLogger(WallpaperSyncService.class);
    private final BingWallpaperClient client; private final WallpaperRepository repository; private final WallpaperProperties properties;
    public WallpaperSyncService(BingWallpaperClient client, WallpaperRepository repository, WallpaperProperties properties) { this.client=client; this.repository=repository; this.properties=properties; }
    @EventListener(ApplicationReadyEvent.class) public void syncOnStartup() { if (properties.isSyncOnStartup()) sync(); }
    @Scheduled(cron = "${wallpaper.sync-cron}") public void scheduledSync() { sync(); }
    @Transactional public void sync() {
        try {
            for (BingWallpaperClient.BingImage image : client.fetch()) {
                LocalDate date = LocalDate.parse(image.getDate());
                Wallpaper wallpaper = repository.findByWallpaperDate(date).orElseGet(Wallpaper::new);
                wallpaper.setWallpaperDate(date); wallpaper.setImageId(image.getImageId()); wallpaper.setTitle(image.getTitle()); wallpaper.setCopyright(image.getCopyright());
                wallpaper.setThumbnailUrl(image.getThumbnailUrl()); wallpaper.setImage4kUrl(image.getImage4kUrl()); wallpaper.setSourceUrl(image.getSourceUrl());
                repository.save(wallpaper);
            }
            log.info("Bing wallpaper sync completed");
        } catch (Exception e) { log.error("Bing wallpaper sync failed; existing data was preserved", e); }
    }
}
