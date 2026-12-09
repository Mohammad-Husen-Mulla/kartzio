package com.kartzio.ecommerce.exception;

import com.kartzio.ecommerce.constants.MessageConstants;
import com.kartzio.ecommerce.dto.ErrorResponseDTO;
import com.kartzio.ecommerce.exception.category.CategoryNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleGlobalException(Exception exception) {

        ErrorResponseDTO errorResponseDTO = generateErrorResponseDto(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                MessageConstants.INTERNAL_SERVER_ERROR);
        return ResponseEntity.internalServerError().body(errorResponseDTO);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleCategoryNotFoundException(Exception exception){

        ErrorResponseDTO errorResponseDTO = generateErrorResponseDto(
                HttpStatus.BAD_REQUEST.value(),
                exception.getMessage());

        return ResponseEntity.badRequest().body(errorResponseDTO);
    }

    private ErrorResponseDTO generateErrorResponseDto(int httpStatus, String message) {
       return ErrorResponseDTO
               .builder()
               .message(message)
               .statusCode(httpStatus)
               .timestamp(LocalDateTime.now())
               .build();
    }
}
