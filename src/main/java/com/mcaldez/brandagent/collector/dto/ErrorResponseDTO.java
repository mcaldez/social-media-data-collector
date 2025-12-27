package com.mcaldez.brandagent.collector.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Standard error response returned by the API")
public class ErrorResponseDTO {
    @Schema(example = "VAL-001", description = "Unique error code")
    private String errorCode;
    @Schema(example = "Missing required parameter: channelId", description = "Detailed error message")
    private String message;
    @Schema(example = "400", description = "HTTP status code")
    private int status;
    @Schema(example = "2025-09-16T12:34:56Z", description = "Time when the error occurred")
    private String timestamp;

    public ErrorResponseDTO(String errorCode, String message, int status, String timestamp) {
        this.errorCode = errorCode;
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
