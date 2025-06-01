package org.javadev.bankapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static org.javadev.bankapi.constant.Regexp.PHONE_REGEXP;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhoneDataDTO {

    private Long id;

    @NotNull(message = "User ID is mandatory")
    private Long userId;

    @NotBlank(message = "Phone is mandatory")
    @Pattern(regexp = PHONE_REGEXP, message = "Phone must be in the format 79871234567")
    private String phone;

}
