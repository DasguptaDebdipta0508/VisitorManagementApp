package com.dd.advice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.dd.exception.ResourceAlreadyExistsException;
import com.dd.exception.ResourceNotFoundException;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. RESOURCE NOT FOUND (Returns 404)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    // 2. BEAN VALIDATION FAILURES (Returns 400)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage())
        );
        return buildResponse(HttpStatus.BAD_REQUEST, "Validation failed: " + errors.toString(), request);
    }

    // 3. DATABASE INTEGRITY / UNIQUE CONSTRAINT VIOLATIONS (Returns 409)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResponse> handleDataIntegrityViolation(DataIntegrityViolationException ex, HttpServletRequest request) {
        String clientMessage = "Database operation rejected due to a data integrity constraint failure.";
        if (ex.getRootCause() != null && ex.getRootCause().getMessage() != null) {
            String rootMessage = ex.getRootCause().getMessage().toLowerCase();
            if (rootMessage.contains("duplicate") || rootMessage.contains("uk_") || rootMessage.contains("unique")) {
                clientMessage = "Operation rejected: A record with this unique identifier (Email, Phone, or Name) already exists.";
            }
        }
        return buildResponse(HttpStatus.CONFLICT, clientMessage, request);
    }

    // 4. MALFORMED JSON BODY (Returns 400 Bad Request)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleMalformedJson(HttpMessageNotReadableException ex, HttpServletRequest request) {
        String message = "Malformed JSON request body. Please verify your JSON syntax correctness.";
        return buildResponse(HttpStatus.BAD_REQUEST, message, request);
    }

    // 5. METHOD PARAMETER TYPE MISMATCH (Returns 400 Bad Request - Null-Safe Upgrade)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        String targetType = ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "UnknownType";
        String message = String.format("The parameter '%s' expected a value of type '%s', but received '%s'.", 
                ex.getName(), targetType, ex.getValue());
        return buildResponse(HttpStatus.BAD_REQUEST, message, request);
    }

    // 6. WRONG HTTP METHOD (Returns 405 Method Not Allowed)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
        String message = String.format("HTTP method '%s' is not supported for this endpoint. Supported methods are: %s", 
                ex.getMethod(), ex.getSupportedHttpMethods());
        return buildResponse(HttpStatus.METHOD_NOT_ALLOWED, message, request);
    }
    
    // 7. EXPLICIT BUSINESS RESOURCE DUPLICATES (Returns 409 Conflict)
    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleResourceAlreadyExists(ResourceAlreadyExistsException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage(), request);
    }

    // 8. NEW: ILLEGAL / INVALID ARGUMENT INTERCEPTOR (Returns 400 Bad Request)
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
    }

    // 9. GLOBAL CATCH-ALL (Returns 500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, HttpServletRequest request) {
        // Appends original exception text dynamically to aid local debugging visibility
        String message = "An unexpected internal server error occurred: ";
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, message, request);
    }

    // Reusable private helper to keep the handler completely clean and DRY!
    private ResponseEntity<ErrorResponse> buildResponse(HttpStatus status, String message, HttpServletRequest request) {
        ErrorResponse errorResponse = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI()
        );
        return new ResponseEntity<>(errorResponse, status);
    }
}