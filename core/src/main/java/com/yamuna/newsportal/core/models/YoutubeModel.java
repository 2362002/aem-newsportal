package com.yamuna.newsportal.core.models;
import javax.annotation.PostConstruct;

import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import org.apache.sling.api.resource.Resource;

@Model(adaptables = Resource.class)

public class YoutubeModel {

    @ValueMapValue
    private String youtubeUrl;

    private String embedUrl;

    @PostConstruct
    protected void init() {

        if (youtubeUrl != null && !youtubeUrl.isEmpty()) {

            // Standard YouTube URL
            if (youtubeUrl.contains("watch?v=")) {
                embedUrl = youtubeUrl.replace("watch?v=", "embed/");
            }

            // Shortened URL (youtu.be)
            else if (youtubeUrl.contains("youtu.be/")) {
                String videoId = youtubeUrl.split("youtu.be/")[1].split("\\?")[0];
                embedUrl = "https://www.youtube.com/embed/" + videoId;
            }

            // Already embed URL
            else if (youtubeUrl.contains("embed/")) {
                embedUrl = youtubeUrl;
            }
        }
    }

    public String getEmbedUrl() {
        return embedUrl;
    }
    
}

