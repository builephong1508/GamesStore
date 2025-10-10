package com.phongle.demo_project.a_common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    private int status;

    private boolean success;

    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String code;

    private T data;

    private LocalDateTime timestamp;

//    public ApiResponse(int status, boolean success, String message, String code, T data) {
//        this.status = status;
//        this.success = success;
//        this.message = message;
//        this.code = code;
//        this.data = data;
//        this.timestamp = LocalDateTime.now();
//    }
}
