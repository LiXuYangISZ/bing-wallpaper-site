package com.example.wallpaper.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "wallpaper")
public class WallpaperProperties {
    private String bingEndpoint;
    private String syncCron;
    private boolean syncOnStartup;
    private int requestTimeoutMs;
    public String getBingEndpoint() { return bingEndpoint; }
    public void setBingEndpoint(String v) { bingEndpoint = v; }
    public String getSyncCron() { return syncCron; }
    public void setSyncCron(String v) { syncCron = v; }
    public boolean isSyncOnStartup() { return syncOnStartup; }
    public void setSyncOnStartup(boolean v) { syncOnStartup = v; }
    public int getRequestTimeoutMs() { return requestTimeoutMs; }
    public void setRequestTimeoutMs(int v) { requestTimeoutMs = v; }
}
