package com.example.demo.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFound(
    		UsernameNotFoundException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
        		ApiResponse.builder()
        		.code(404)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse> handleBadRequestException(
    		BadRequestException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
        		ApiResponse.builder()
        		.code(400)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }
    
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse> handleUnauthorizedException(
    		UnauthorizedException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.UNAUTHORIZED.value());
        error.put("error", "UNAUTHORIZED");
        error.put("message", ex.getMessage());
        error.put("path", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
        		ApiResponse.builder()
        		.code(401)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGeneralException(
    		Exception ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
        		ApiResponse.builder()
        		.code(500)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }
    
    @ExceptionHandler(ServerException.class)
    public ResponseEntity<ApiResponse> handleServerException(
    		ServerException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
        		ApiResponse.builder()
        		.code(500)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }

    @ExceptionHandler(MethodNotAllowed.class)
    public ResponseEntity<ApiResponse> handleGeneralMethodNotAllowed(
    		MethodNotAllowed ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(
        		ApiResponse.builder()
        		.code(405)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }
    
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse> handleAccessDeniedException(
    		AccessDeniedException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
        		ApiResponse.builder()
        		.code(403)
        		.message(ex.getMessage())
        		.data(error)
        		.build());
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleMethodArgumentNotValidException(
    		MethodArgumentNotValidException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        
        Map<String, String> fieldError = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(er -> {
        	fieldError.put(er.getField(), er.getDefaultMessage());
        });
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
        		ApiResponse.builder()
        		.code(400)
        		.message(ex.getMessage())
        		.data(error)
        		.fieldError(fieldError)
        		.build());
    }
    
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse> handleConstraintViolationException(
    		ConstraintViolationException ex,
    		HttpServletRequest request) {
    	
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("path", request.getRequestURI());
        
        Map<String, String> fieldError = new LinkedHashMap<>();
        ex.getConstraintViolations().forEach(violation -> {
            String field = violation.getPropertyPath()
                                    .toString()
                                    .replaceAll(".*\\.", "");
            fieldError.put(field, violation.getMessage());
        });
        
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
        		ApiResponse.builder()
        		.code(400)
        		.message(ex.getMessage())
        		.data(error)
        		.fieldError(fieldError)
        		.build());
    }
}
