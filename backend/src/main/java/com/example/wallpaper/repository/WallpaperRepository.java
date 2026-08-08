package com.example.wallpaper.repository;

import com.example.wallpaper.model.Wallpaper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WallpaperRepository extends JpaRepository<Wallpaper, Long> {
    Optional<Wallpaper> findByWallpaperDate(LocalDate date);
    Page<Wallpaper> findByWallpaperDateBetween(LocalDate from, LocalDate to, Pageable pageable);
    List<Wallpaper> findAllByOrderByWallpaperDateDesc();
}
