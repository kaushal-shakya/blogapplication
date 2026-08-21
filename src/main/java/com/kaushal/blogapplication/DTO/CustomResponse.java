package com.kaushal.blogapplication.DTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomResponse {

    private HttpStatusCode httpStatusCode;

    private String developerMessage;

    private Boolean status;
}
