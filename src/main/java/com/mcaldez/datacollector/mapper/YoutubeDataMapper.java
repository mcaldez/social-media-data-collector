package com.mcaldez.datacollector.mapper;

import com.mcaldez.datacollector.dto.*;
import com.mcaldez.datacollector.dto.ChannelItem;
import com.mcaldez.datacollector.dto.YoutubeDataDTO;

public class YoutubeDataMapper {

    public static YoutubeDataDTO fromChannelItem(ChannelItem item) {
        return new YoutubeDataDTO(
                item.getId(),
                item.getSnippet().getTitle(),
                item.getSnippet().getDescription(),
                item.getStatistics().getSubscriberCount(),
                item.getStatistics().getViewCount(),
                item.getStatistics().getVideoCount(),
                item.getSnippet().getPublishedAt(),
                item.getSnippet().getCustomUrl(),
                item.getSnippet().getThumbnails().getHigh().getUrl()
        );
    }
}
