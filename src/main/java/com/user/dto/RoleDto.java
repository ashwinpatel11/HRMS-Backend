package com.user.dto;

import com.user.enums.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RoleDto(
        long id,

        String name,

        @NotNull(message = "grade should not null")
        @NotBlank(message = "grade can not be blank")
        @Size(min = 1, max = 50, message = "grade must be between 1 and 10 characters")
        String grade,

        @NotNull(message = "description should not null")
        @NotBlank(message = "description can not be blank")
        @Size(min = 3, max = 50, message = "role must be between 3 and 50 characters")
        String description

)
{

}

