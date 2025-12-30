package com.mcaldez.datacollector.repository;

import com.mcaldez.datacollector.entity.YoutubeChannelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface YoutubeChannelRepository extends JpaRepository<YoutubeChannelEntity, UUID> {

    Optional<YoutubeChannelEntity> findByChannelId(String id);
    Boolean existsByChannelId(String id);
    List<YoutubeChannelEntity> findAll();
}
