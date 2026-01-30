package com.example.dto;

import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.Date;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountDTO {
    @NotBlank(message = "Username is required!")
            @Size(min = 2, max = 10, message = "Username length must be 2 - 10")
    String username;

    @Email(message = "Email is not corredct format")
    String email;

    @Min(value = 0, message = "Quantity must be 0 - 50")
    @Max(value = 50, message = "Quantity must be 0 - 50")
    Integer quantity;

    @Past(message = "Birthday must be in the past")
    Date birthday;

    @Future(message = "Event Date must be in the future")
    Date eventDate;
}
