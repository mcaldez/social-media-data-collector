package com.mcaldez.brandagent.collector.exception;

public class ChannelNotFoundException extends RuntimeException {

    private final ErrorCode errorCode;

    public ChannelNotFoundException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public ChannelNotFoundException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public ChannelNotFoundException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    public ChannelNotFoundException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public ErrorCode getError() {
        return this.errorCode;
    }


    public String getErrorCode() {
        return errorCode.getCode();
    }

    @Override
    public String toString() {
        return "BusinessException{" +
                "errorCode='" + errorCode.getCode() + '\'' +
                ", message='" + errorCode.getMessage() + '\'' +
                '}';
    }
}
