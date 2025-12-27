package com.mcaldez.brandagent.collector.swagger;

public class SwaggerExamples {

    public static final String ERROR_CHANNEL_NOT_FOUND = """
        {
          "errorCode": "BUS-404",
          "message": "No channel data found for the given ID.",
          "status": 404,
          "timestamp": "2025-09-15T12:34:56"
        }
        """;

    public static final String ERROR_INTERNAL_SERVER = """
        {
          "errorCode": "SYS-999",
          "message": "An unexpected internal error occurred.",
          "status": 500,
          "timestamp": "2025-09-15T12:34:56"
        }
        """;

    public static final String SAMPLE_YOUTUBE_DATA = """
        {
          "channelId": "UC_x5XG1OV2P6uZZ5FSM9Ttw",
          "title": "Google Developers",
          "description": "The Google Developers channel features talks, tutorials, and the latest news about Google technology.",
          "publishedAt": "2007-08-23T00:00:00Z",
          "subscriberCount": 2580000,
          "videoCount": 5200,
          "viewCount": 195000000
        }
        """;

    public static final String ERROR_MISSING_PARAM = """
        {
          "errorCode": "VAL-001",
          "message": "Missing required parameter: channelId",
          "status": 400,
          "timestamp": "2025-09-15T12:00:00"
        }
        """;
}
