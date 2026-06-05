package com.dd.advice;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
    
    private int status;        // e.g., 404, 400
    private String error;      // e.g., "Not Found", "Bad Request"
    private String message;    // The actual error message (e.g., "Employee record not found")
    private String path;       // The API URL endpoint that failed
}