package com.example.demo.dto.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
@Setter
@NoArgsConstructor
public class ResponseApi<T> {
    private String status;
    private T data;
    private String message;
    private String errorCode;
    private String details;

    public static <T> ResponseApi<T> success(T data, String message) {
        ResponseApi<T> response = new ResponseApi<>();
        response.setStatus(ResponseStatus.SUCCESS);
        response.setData(data);
        response.setMessage(message);
        return response;
    }

    public static <T> ResponseApi<T> error(String errorCode, String message, String details) {
        ResponseApi<T> response = new ResponseApi<>();
        response.setStatus(ResponseStatus.ERROR);
        response.setErrorCode(errorCode);
        response.setMessage(message);
        response.setDetails(details);
        return response;
    }

}
