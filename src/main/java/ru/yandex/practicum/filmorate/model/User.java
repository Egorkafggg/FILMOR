package ru.yandex.practicum.filmorate.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    @NotBlank(message = "Email can not be empty")
    @Email(message = "Email must contain '@' symbol and be valid")
    private String email;
    private String name;
    @NotBlank(message = "Login cannot be empty")
    //@Pattern(regexp = "\\S*$", message = "Login cannot contain whitespace")
    private String login;
    @NonNull
    private LocalDate birthday;
    private Set<Long> friends;
}
