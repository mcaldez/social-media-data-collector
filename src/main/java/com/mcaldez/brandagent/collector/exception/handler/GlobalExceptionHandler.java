package com.mcaldez.brandagent.collector.exception.handler;

import com.mcaldez.brandagent.collector.exception.ChannelNotFoundException;
import com.mcaldez.brandagent.collector.exception.DataFormatException;
import com.mcaldez.brandagent.collector.exception.ErrorCode;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.mcaldez.brandagent.collector.dto.ErrorResponseDTO;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ChannelNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleChannelNotFound(ChannelNotFoundException ex) {
        return buildErrorResponse(
                ex.getErrorCode(),
                ex.getMessage(),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler(DataFormatException.class)
    public ResponseEntity<ErrorResponseDTO> handleDataFormatException(DataFormatException ex) {
        return buildErrorResponse(
                ex.getErrorCode(),
                ex.getMessage(),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponseDTO> handleMissingParam(MissingServletRequestParameterException ex) {
        String param = ex.getParameterName();
        return buildErrorResponse(
                ErrorCode.VAL_MISSING_PARAM.getCode(),
                ErrorCode.VAL_MISSING_PARAM.formattedMessage(param),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponseDTO> handleDataAccessException(DataAccessException ex) {
        return buildErrorResponse(
                ErrorCode.SYS_DATABASE_ERROR.getCode(),
                ErrorCode.SYS_DATABASE_ERROR.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGeneralException(Exception ex) {
        return buildErrorResponse(
                ErrorCode.SYS_UNEXPECTED.getCode(),
                ErrorCode.SYS_UNEXPECTED.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    private ResponseEntity<ErrorResponseDTO> buildErrorResponse(String code, String message, HttpStatus status) {
        ErrorResponseDTO error = new ErrorResponseDTO(
                code,
                message,
                status.value(),
                LocalDateTime.now().toString()
        );
        return new ResponseEntity<>(error, status);
    }
}
