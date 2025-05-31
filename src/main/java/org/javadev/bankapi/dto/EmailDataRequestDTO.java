package org.javadev.bankapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import static org.javadev.bankapi.constant.Regexp.EMAIL_REGEXP;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmailDataRequestDTO {

    @NotBlank(message = "Email is mandatory")
    @Email(regexp = EMAIL_REGEXP, message = "Email should be valid")
    @Size(max = 200, message = "Email must not exceed 200 characters")
    private String email;

}