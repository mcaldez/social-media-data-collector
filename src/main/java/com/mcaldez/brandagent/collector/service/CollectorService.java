package com.mcaldez.brandagent.collector.service;

import com.mcaldez.brandagent.collector.client.YoutubeClient;

import com.mcaldez.brandagent.collector.dto.PagedYoutubeDataDTO;
import com.mcaldez.brandagent.collector.dto.YoutubeChannelResponse;
import com.mcaldez.brandagent.collector.dto.YoutubeDataDTO;
import com.mcaldez.brandagent.collector.entity.YoutubeChannelEntity;
import com.mcaldez.brandagent.collector.exception.ChannelNotFoundException;
import com.mcaldez.brandagent.collector.exception.DataFormatException;
import com.mcaldez.brandagent.collector.mapper.YoutubeChannelMapper;
import com.mcaldez.brandagent.collector.mapper.YoutubeDataMapper;
import com.mcaldez.brandagent.collector.repository.YoutubeChannelRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;

import static com.mcaldez.brandagent.collector.exception.ErrorCode.*;

@Service
public class CollectorService {

    private static final Logger logger = LoggerFactory.getLogger(CollectorService.class);

    private final YoutubeChannelRepository repository;

    private final YoutubeClient youtubeClient;

    @Value("${youtube.api.key}")
    private String apiKey;

    public CollectorService(YoutubeChannelRepository repository, YoutubeClient youtubeClient) {
        this.repository = repository;
        this.youtubeClient = youtubeClient;
    }
    public YoutubeDataDTO fetchChannelData(String channelId) {
        YoutubeChannelResponse response = getChannelResponse(channelId);
        if (response.getItems() != null && !response.getItems().isEmpty()) {
            logger.info("Channel data successfully retrieved for channelId: {}", channelId);
            YoutubeDataDTO dto = YoutubeDataMapper.fromChannelItem(response.getItems().get(0));
            YoutubeChannelEntity entity = findOrCreateEntity(channelId, dto);
            try {
                repository.save(entity);
            } catch (DataAccessException e) {
                logger.error("Failed to save channel data for channelId: {}", channelId, e);
                throw e;
            }
            logger.info("Channel data saved to repository for channelId: {}", channelId);
            return dto;
        } else {
            logger.warn("Channel data not found for channelId: {}", channelId);
            throw new ChannelNotFoundException(BUS_CHANNEL_NOT_FOUND);
        }
    }

    public YoutubeDataDTO getLocalChannelData(@RequestParam String channelId) {
        logger.info("Fetching local YouTube channel data for channelId={}", channelId);
        return repository.findByChannelId(channelId)
                .map(entity -> {
                    logger.info("Channel found in database: {}", entity.getTitle());
                    return YoutubeChannelMapper.toDto(entity);
                }).orElseThrow(() -> {
                    logger.error("No local data found for channelId={}", channelId);
                    return new ChannelNotFoundException(BUS_CHANNEL_NOT_FOUND);
                });
    }

    public PagedYoutubeDataDTO getAllLocalChannelData(Pageable pageable) {
        logger.info("Fetching local YouTube channel data from page = {}", pageable);
        Page<YoutubeChannelEntity> page = repository.findAll(pageable);
        List<YoutubeDataDTO> dataDTOList = page
                .getContent()
                .stream()
                .map(YoutubeChannelMapper::toDto)
                .toList();
        return new PagedYoutubeDataDTO(
                dataDTOList,
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber());
    }

    public YoutubeDataDTO fetchLiveChannelData(String channelId) {
        YoutubeChannelResponse response = getChannelResponse(channelId);
        if (response.getItems() != null && !response.getItems().isEmpty()) {
            logger.info("Live channel data successfully retrieved for channelId: {}", channelId);
            YoutubeDataDTO dto = YoutubeDataMapper.fromChannelItem(response.getItems().get(0));
            return dto;
        } else {
            logger.warn("Live channel data not found for channelId: {}", channelId);
            throw new ChannelNotFoundException(BUS_CHANNEL_NOT_FOUND);
        }
    }

    private YoutubeChannelEntity findOrCreateEntity(String channelId, YoutubeDataDTO dto) {
        return repository
                .findByChannelId(channelId)
                .map(existing -> {
                    return updateEntityFromDto(dto, existing);
                })
                .orElse(YoutubeChannelMapper.toEntity(dto));
    }

    private YoutubeChannelResponse getChannelResponse(String channelId) {
        String part = "snippet,statistics";
        return youtubeClient.getChannelInfo(part, channelId, apiKey);
    }
    private YoutubeChannelEntity updateEntityFromDto(YoutubeDataDTO dto, YoutubeChannelEntity existing) {
        try {
            existing.setTitle(dto.getTitle());
            existing.setDescription(dto.getDescription());
            existing.setSubscriberCount(parseLongSafe(dto.getSubscribers()));
            existing.setViewCount(parseLongSafe(dto.getTotalViews()));
            existing.setVideoCount(parseLongSafe(dto.getTotalVideos()));
            existing.setLastUpdated(LocalDateTime.now());
        } catch (NumberFormatException e) {
            logger.error("Failed to parse numeric values for channelId: {}", existing.getChannelId(), e);
            throw new DataFormatException(VAL_INVALID_FORMAT);
        }
        return existing;
    }

    private long parseLongSafe(String value) {
        if (value == null || value.isEmpty()) return 0L;
        return Long.parseLong(value);
    }

}
