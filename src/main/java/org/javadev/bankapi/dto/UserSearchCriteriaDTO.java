package org.javadev.bankapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserSearchCriteriaDTO {

    private String name;

    private String phone;

    private String email;

    private LocalDate dateOfBirth;

    private int page;

    private int size;

}