package org.javadev.bankapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static org.javadev.bankapi.constant.Regexp.EMAIL_REGEXP;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailDataDTO {

    private Long id;

    @NotNull(message = "User ID is mandatory")
    private Long userId;

    @NotBlank(message = "Email is mandatory")
    @Email(regexp = EMAIL_REGEXP, message = "Email should be valid")
    @Size(max = 200, message = "Email must not exceed 200 characters")
    private String email;

}
