package org.javadev.bankapi.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private Long id;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 500, message = "Name must not exceed 500 characters")
    private String name;

    @NotNull(message = "Date of birth is mandatory")
    private LocalDate dateOfBirth;

    @JsonIgnore
    @NotBlank(message = "Password is mandatory")
    @Size(min = 8, max = 500, message = "Password must be between 8 and 500 characters")
    private String password;

    @NotNull(message = "Account is mandatory")
    private AccountDTO account;

    @NotEmpty(message = "At least one email is required")
    @Valid
    private Set<EmailDataDTO> emails;

    @NotEmpty(message = "At least one phone number is required")
    @Valid
    private Set<PhoneDataDTO> phones;

    @Override
    public String toString() {
        return "UserDTO{" +
            "id=" + id +
            ", name='" + name + '\'' +
            ", dateOfBirth=" + dateOfBirth +
            ", password='" + password + '\'' +
            ", account=" + account +
            ", emails=" + emails +
            ", phones=" + phones +
            '}';
    }

}
