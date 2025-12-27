package com.mcaldez.brandagent.collector.exception;

public enum ErrorCode {

    // 4xx - Client Errors (Sintaxis y Validaciones)
    VAL_MISSING_PARAM("VAL-001", "Missing required parameter: {param}"),
    VAL_INVALID_FORMAT("VAL-002", "Invalid data format for field: {field}"),
    VAL_INVALID_CHANNEL_ID("VAL-003", "The provided channel ID is invalid."),

    // 404 - Not found
    BUS_CHANNEL_NOT_FOUND("BUS-404", "No channel data found for the given ID."),
    // 404 - Business Rule Violations
    BUS_CHANNEL_NOT_ALLOWED("BUS-002", "This channel is not eligible for processing."),

    // 5xx - Server or Infrastructure Errors
    EXT_YOUTUBE_FAILURE("EXT-001", "Failed to fetch data from the YouTube API."),
    SYS_DATABASE_ERROR("SYS-001", "Database error while saving channel data."),
    SYS_UNEXPECTED("SYS-999", "An unexpected internal error occurred.");

    private final String code;
    private final String message;

    ErrorCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String formattedMessage(Object... args) {
        return message.replace("{param}", "%s").formatted(args[0]);
    }
}
