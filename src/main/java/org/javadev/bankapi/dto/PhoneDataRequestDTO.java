package org.javadev.bankapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import static org.javadev.bankapi.constant.Regexp.PHONE_REGEXP;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PhoneDataRequestDTO {

    @NotBlank(message = "Phone is mandatory")
    @Pattern(regexp = PHONE_REGEXP, message = "Phone must be in the format 79871234567")
    @Size(max = 13, message = "Phone must not exceed 13 digits")
    private String phone;

}