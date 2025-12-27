package com.mcaldez.brandagent.collector.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "YoutubeDataDTO", description = "Details of a YouTube channel")
public class YoutubeDataDTO {

    @Schema(description = "Unique identifier of the YouTube channel",
            example = "UC_x5XG1OV2P6uZZ5FSM9Ttw",
            required = true)
    private String channelId;
    @Schema(description = "Title or name of the channel",
            example = "Google Developers",
            required = true)
    private String title;
    @Schema(description = "Description of the channel",
            example = "The Google Developers channel features talks, tutorials, and the latest news about Google technology.")
    private String description;
    @Schema(description = "Number of subscribers of the channel",
            example = "2,580,000")
    private String subscribers;
    @Schema(description = "Total number of views of all videos in the channel",
            example = "195,000,000")
    private String totalViews;
    @Schema(description = "Total number of videos uploaded in the channel",
            example = "5,200")
    private String totalVideos;

    @Schema(description = "Date when the YouTube channel was created", example = "2010-08-23T17:00:00Z")
    private String publishedAt;

    @Schema(description = "Custom URL of the YouTube channel, if available", example = "https://www.youtube.com/c/GoogleDevelopers")
    private String customUrl;

    @Schema(description = "URL of the main thumbnail image of the channel", example = "https://yt3.ggpht.com/ytc/AAUvwng.../s800-c-k-c0x00ffffff-no-rj")
    private String thumbnailUrl;

    public YoutubeDataDTO() {}

    public YoutubeDataDTO(String channelId, String title, String description, String subscribers, String totalViews, String totalVideos, String publishedAt, String customUrl, String thumbnailUrl) {
        this.channelId = channelId;
        this.title = title;
        this.description = description;
        this.subscribers = subscribers;
        this.totalViews = totalViews;
        this.totalVideos = totalVideos;
        this.publishedAt = publishedAt;
        this.customUrl = customUrl;
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSubscribers() {
        return subscribers;
    }

    public void setSubscribers(String subscribers) {
        this.subscribers = subscribers;
    }

    public String getTotalViews() {
        return totalViews;
    }

    public void setTotalViews(String totalViews) {
        this.totalViews = totalViews;
    }

    public String getTotalVideos() {
        return totalVideos;
    }

    public void setTotalVideos(String totalVideos) {
        this.totalVideos = totalVideos;
    }

    public String getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(String publishedAt) {
        this.publishedAt = publishedAt;
    }

    public String getCustomUrl() {
        return customUrl;
    }

    public void setCustomUrl(String customUrl) {
        this.customUrl = customUrl;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }
}
