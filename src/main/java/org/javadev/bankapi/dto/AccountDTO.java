package org.javadev.bankapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {

    private Long id;

    @NotNull(message = "User ID is mandatory")
    private Long userId;

    @NotNull(message = "Balance is mandatory")
    @DecimalMin(value = "0.01", inclusive = false, message = "Balance must be greater than zero")
    private BigDecimal balance;

    @NotNull(message = "Initial deposit is mandatory")
    @DecimalMin(value = "0.01", inclusive = false, message = "Initial deposit must be greater than zero")
    private BigDecimal initialDeposit;

}
