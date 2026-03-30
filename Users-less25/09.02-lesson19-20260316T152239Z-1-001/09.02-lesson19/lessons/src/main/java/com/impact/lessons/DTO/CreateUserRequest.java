package com.impact.lessons.DTO;

import lombok.Data;
import org.jspecify.annotations.Nullable;

import java.time.LocalDate;


@Data
public class CreateUserRequest {
    private String firstName;
    private String lastName;
    private LocalDate birthDate;

    private String username;
    private String password;

    public @Nullable CharSequence getPassword() {
    }
}
