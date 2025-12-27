package com.mcaldez.brandagent.collector.exception;

public class DataFormatException extends RuntimeException {

    private final ErrorCode errorCode;

    public DataFormatException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public DataFormatException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public DataFormatException(ErrorCode errorCode, Throwable cause) {
        super(errorCode.getMessage(), cause);
        this.errorCode = errorCode;
    }

    public DataFormatException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }


    public String getErrorCode() {
        return errorCode.getCode();
    }

    @Override
    public String toString() {
        return "DataFormatException{" +
                "errorCode='" + errorCode.getCode() + '\'' +
                ", message='" + errorCode.getMessage() + '\'' +
                '}';
    }
}
