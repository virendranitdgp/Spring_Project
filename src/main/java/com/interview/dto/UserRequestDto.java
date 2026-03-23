package com.interview.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserRequestDto {

    @NotBlank
    private String name;
    @Email
    private String email;
    private String gender;
    @NotNull()
    @Pattern(
            regexp = "",
            message = ""
    )
    private String mobile;
    @Min(18)
    @Max((80))
    private int age;
    @NotNull
    private String nationality;
}
