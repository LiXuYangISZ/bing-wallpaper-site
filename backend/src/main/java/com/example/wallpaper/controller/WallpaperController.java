package com.example.wallpaper.controller;

import com.example.wallpaper.model.Wallpaper;
import com.example.wallpaper.repository.WallpaperRepository;
import com.example.wallpaper.service.WallpaperSyncService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/wallpapers")
@CrossOrigin
public class WallpaperController {
    private final WallpaperRepository repository;
    private final WallpaperSyncService syncService;
    public WallpaperController(WallpaperRepository repository, WallpaperSyncService syncService) { this.repository=repository; this.syncService=syncService; }
    @PostMapping("/sync") public ResponseEntity<Void> sync() { syncService.sync(); return ResponseEntity.accepted().build(); }
    @GetMapping("/today") public ResponseEntity<Wallpaper> today() { return byLocalDate(LocalDate.now()); }
    @GetMapping("/{date}") public ResponseEntity<Wallpaper> byDate(@PathVariable String date) { return byLocalDate(LocalDate.parse(date)); }
    private ResponseEntity<Wallpaper> byLocalDate(LocalDate date) { return repository.findByWallpaperDate(date).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @GetMapping public Page<Wallpaper> list(@RequestParam(required=false) String from, @RequestParam(required=false) String to, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="24") int size) {
        LocalDate start = from == null ? LocalDate.of(2000,1,1) : LocalDate.parse(from); LocalDate end = to == null ? LocalDate.of(2999,12,31) : LocalDate.parse(to);
        return repository.findByWallpaperDateBetween(start, end, PageRequest.of(Math.max(0,page), Math.min(Math.max(1,size),100), Sort.by(Sort.Direction.DESC,"wallpaperDate")));
    }
    @GetMapping("/months") public List<String> months() { return repository.findAllByOrderByWallpaperDateDesc().stream().map(w -> w.getWallpaperDate().toString().substring(0,7)).distinct().collect(Collectors.toList()); }
    @GetMapping("/{date}/download") public ResponseEntity<Void> download(@PathVariable String date, @RequestParam(defaultValue="4k") String quality) {
        Optional<Wallpaper> item = repository.findByWallpaperDate(LocalDate.parse(date)); if (!item.isPresent()) return ResponseEntity.notFound().build();
        String url = "thumbnail".equalsIgnoreCase(quality) ? item.get().getThumbnailUrl() : item.get().getImage4kUrl();
        return ResponseEntity.status(302).header("Location", url).build();
    }
}
