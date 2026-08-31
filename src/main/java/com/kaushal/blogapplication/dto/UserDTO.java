package com.kaushal.blogapplication.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserDTO {

    private Long userId;

    @NotBlank
    @Size(min=4, message = "Username must be min of 4 characters")
    private String name;

    @NotBlank
    @Email(message = "Email address is not valid")
    private String email;

    @NotBlank // checks for at least one non-whitespace character
    @Size(min=3, max = 10)
    private String password;

    @Positive
    private int age;

    @Pattern(regexp = "M|F", message = "Gender must be MALE or FEMALE")
    private String gender;
}
