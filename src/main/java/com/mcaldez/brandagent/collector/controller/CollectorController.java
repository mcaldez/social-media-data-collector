package com.mcaldez.brandagent.collector.controller;

import com.mcaldez.brandagent.collector.dto.PagedYoutubeDataDTO;
import com.mcaldez.brandagent.collector.dto.YoutubeDataDTO;
import com.mcaldez.brandagent.collector.service.CollectorService;
import com.mcaldez.brandagent.collector.swagger.SwaggerExamples;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

@RestController
@RequestMapping("/api/collector")
@Tag(name = "YouTube Collector", description = "Endpoints to collect and query YouTube channel data")
public class CollectorController {

    private static final Logger logger = LoggerFactory.getLogger(CollectorController.class);
    private final CollectorService collectorService;

    public CollectorController(CollectorService collectorService) {
        this.collectorService = collectorService;
    }

    @GetMapping("/youtube")
    @Operation(
            summary = "Fetch YouTube channel data",
            description = "Retrieves detailed information of a YouTube channel by its `channelId`. "
                    + "The data is fetched directly from the YouTube API and stored in the local database."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Channel data successfully retrieved",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = YoutubeDataDTO.class),
                            examples = {
                                    @ExampleObject(
                                            name = "Sample Response",
                                            value = SwaggerExamples.SAMPLE_YOUTUBE_DATA
                                    )})),
    })
    public YoutubeDataDTO getYoutubeChannelData(
            @Parameter(description = "The unique ID of the YouTube channel", example = "UC_x5XG1OV2P6uZZ5FSM9Ttw", required = true)
            @RequestParam
            String channelId) {
        return collectorService.fetchChannelData(channelId);
    }

    @GetMapping("/youtube/local")
    @Operation(
            summary = "Fetch local YouTube channel data",
            description = "Retrieves information of a YouTube channel previously saved in the local database. "
                    + "If the channel has not yet been fetched from the external API, no data will be available."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Local channel data successfully retrieved",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = YoutubeDataDTO.class),
                            examples = {
                                    @ExampleObject(
                                            name = "Sample Response",
                                            value = SwaggerExamples.SAMPLE_YOUTUBE_DATA
                                    )})),
    })
    public YoutubeDataDTO getLocalYoutubeChannelData(
            @Parameter(
                    description = "The unique ID of the YouTube channel",
                    example = "UC_x5XG1OV2P6uZZ5FSM9Ttw",
                    required = true)
            @RequestParam
            String channelId) {
        return collectorService.getLocalChannelData(channelId);
    }

    @Operation(
            summary = "Fetch live YouTube channel data",
            description = "Retrieves the most up-to-date information of a YouTube channel by its `channelId` "
                    + "directly from the YouTube API, without relying on cached or previously saved data."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Live channel data successfully retrieved",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = YoutubeDataDTO.class),
                            examples = {
                                    @ExampleObject(
                                            name = "Sample Response",
                                            value = SwaggerExamples.SAMPLE_YOUTUBE_DATA
                                    )})),

    })
    @GetMapping("/youtube/live")
    public YoutubeDataDTO getLiveYoutubeChannelData(
            @Parameter(
                    description = "The unique ID of the YouTube channel",
                    example = "UC_x5XG1OV2P6uZZ5FSM9Ttw",
                    required = true)
            @RequestParam
            String channelId) {
        return collectorService.fetchLiveChannelData(channelId);
    }

    @GetMapping("/youtube/all")
    @Operation(
            summary = "Fetch all local YouTube channel data",
            description = "Retrieves a paginated list of all YouTube channels previously saved in the local database. "
                    + "Supports pagination and sorting by channel attributes (default: sort by title)."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Paginated list of local channel data successfully retrieved",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = PagedYoutubeDataDTO.class))),
    })
    public PagedYoutubeDataDTO getAllLocalYoutubeChannelData(
            @ParameterObject
            @PageableDefault(page = 0, size = 10, sort = "title,asc")
            Pageable pageable) {
        return collectorService.getAllLocalChannelData(pageable);
    }

}
