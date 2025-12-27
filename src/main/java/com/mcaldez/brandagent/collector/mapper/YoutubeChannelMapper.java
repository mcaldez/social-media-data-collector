package com.mcaldez.brandagent.collector.mapper;

import com.mcaldez.brandagent.collector.dto.YoutubeDataDTO;
import com.mcaldez.brandagent.collector.entity.YoutubeChannelEntity;

import java.time.LocalDateTime;

public class YoutubeChannelMapper {
    public static YoutubeChannelEntity toEntity(YoutubeDataDTO dto) {
        YoutubeChannelEntity entity = new YoutubeChannelEntity();
        entity.setChannelId(dto.getChannelId());
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setSubscriberCount(Long.parseLong(dto.getSubscribers()));
        entity.setViewCount(Long.parseLong(dto.getTotalViews()));
        entity.setVideoCount(Long.parseLong(dto.getTotalVideos()));
        entity.setPublishedAt(dto.getPublishedAt());
        entity.setCustomUrl(dto.getCustomUrl());
        entity.setThumbnailUrl(dto.getThumbnailUrl());
        entity.setLastUpdated(LocalDateTime.now());
        return entity;
    }

    public static YoutubeDataDTO toDto(YoutubeChannelEntity youtubeChannelEntity) {
        YoutubeDataDTO dto = new YoutubeDataDTO(
                youtubeChannelEntity.getChannelId(),
                youtubeChannelEntity.getTitle(),
                youtubeChannelEntity.getDescription(),
                String.valueOf(youtubeChannelEntity.getSubscriberCount()),
                String.valueOf(youtubeChannelEntity.getViewCount()),
                String.valueOf(youtubeChannelEntity.getVideoCount()),
                youtubeChannelEntity.getPublishedAt(),
                youtubeChannelEntity.getCustomUrl(),
                youtubeChannelEntity.getThumbnailUrl()
        );
        return dto;
    }
}
