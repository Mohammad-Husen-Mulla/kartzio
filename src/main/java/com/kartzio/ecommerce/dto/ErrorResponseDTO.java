package com.kartzio.ecommerce.dto;

import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ErrorResponseDTO {

    private String message;
    private int statusCode;
    private LocalDateTime timestamp;
}
