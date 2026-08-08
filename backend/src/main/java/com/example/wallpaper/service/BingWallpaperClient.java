package com.example.wallpaper.service;

import com.example.wallpaper.config.WallpaperProperties;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import java.util.ArrayList;
import java.util.List;

@Component
public class BingWallpaperClient {
    private final WallpaperProperties properties;
    private final ObjectMapper mapper = new ObjectMapper();
    private final RestTemplate restTemplate;
    public BingWallpaperClient(WallpaperProperties properties) {
        this.properties = properties;
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(properties.getRequestTimeoutMs());
        factory.setReadTimeout(properties.getRequestTimeoutMs());
        restTemplate = new RestTemplate(factory);
    }
    public List<BingImage> fetch() {
        try {
            JsonNode root = mapper.readTree(restTemplate.getForObject(properties.getBingEndpoint(), String.class));
            List<BingImage> result = new ArrayList<>();
            for (JsonNode image : root.path("images")) {
                String id = image.path("hsh").asText();
                String urlBase = image.path("urlbase").asText();
                String startDate = image.path("startdate").asText();
                if (id.isEmpty() || urlBase.isEmpty() || startDate.length() != 8) continue;
                String date = startDate.substring(0, 4) + "-" + startDate.substring(4, 6) + "-" + startDate.substring(6);
                String title = image.path("title").asText("Bing 每日壁纸");
                String copyright = image.path("copyright").asText("");
                String apiUrl = image.path("url").asText();
                String thumbnail = apiUrl.isEmpty() ? "https://www.bing.com" + urlBase + "&w=384&h=216&rs=1&c=4" : "https://www.bing.com" + apiUrl;
                String fourK = "https://www.bing.com" + urlBase + "_UHD.jpg&rf=LaDigue_UHD.jpg";
                result.add(new BingImage(id, date, title, copyright, thumbnail, fourK, "https://www.bing.com" + urlBase + "_UHD.jpg"));
            }
            return result;
        } catch (Exception e) {
            throw new IllegalStateException("Unable to fetch Bing wallpaper data", e);
        }
    }
    public static class BingImage {
        private final String imageId, date, title, copyright, thumbnailUrl, image4kUrl, sourceUrl;
        public BingImage(String imageId, String date, String title, String copyright, String thumbnailUrl, String image4kUrl, String sourceUrl) {
            this.imageId=imageId; this.date=date; this.title=title; this.copyright=copyright; this.thumbnailUrl=thumbnailUrl; this.image4kUrl=image4kUrl; this.sourceUrl=sourceUrl;
        }
        public String getImageId(){return imageId;} public String getDate(){return date;} public String getTitle(){return title;}
        public String getCopyright(){return copyright;} public String getThumbnailUrl(){return thumbnailUrl;} public String getImage4kUrl(){return image4kUrl;} public String getSourceUrl(){return sourceUrl;}
    }
}
