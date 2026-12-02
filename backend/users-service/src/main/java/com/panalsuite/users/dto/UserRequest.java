package com.panalsuite.users.dto;
import jakarta.validation.constraints.*;
import com.panalsuite.users.entity.Role;
public record UserRequest(@NotBlank @Pattern(regexp="[a-zA-Z0-9]{3,40}") String username, @NotBlank @Size(min=8,max=72) String password, @NotNull Role role) {}