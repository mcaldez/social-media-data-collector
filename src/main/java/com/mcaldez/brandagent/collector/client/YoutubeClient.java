package com.mcaldez.brandagent.collector.client;

import com.mcaldez.brandagent.collector.dto.YoutubeChannelResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "youtubeClient", url = "${youtube.api.url}")
public interface YoutubeClient {

    @GetMapping("/channels")
    YoutubeChannelResponse getChannelInfo(
            @RequestParam("part") String part,
            @RequestParam("id") String channelId,
            @RequestParam("key") String apiKey
    );
}
