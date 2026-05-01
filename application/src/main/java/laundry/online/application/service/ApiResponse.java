package laundry.online.application.service;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private String status;
    private String message;
    private T data;
    private LocalDateTime timestamp;

    // Full constructor
    private ApiResponse(String status, String message, T data, LocalDateTime timestamp) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = timestamp;
    }

    private ApiResponse(T data, LocalDateTime timestamp) {
        this.status = "SUCCESS";
        this.data = data;
        this.timestamp = timestamp;
    }

    public static <T> ApiResponse<T> build(String status, String message, T data) {
        return new ApiResponse<>(status, message, data, LocalDateTime.now());
    }

    public static <T> ApiResponse<T> build(T data) {
        return new ApiResponse<>(data, LocalDateTime.now());
    }

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public T getData() { return data; }
    public LocalDateTime getTimestamp() { return timestamp; }
}
