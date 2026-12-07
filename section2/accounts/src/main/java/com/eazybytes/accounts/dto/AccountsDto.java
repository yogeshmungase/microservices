package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Account information"
)
public class AccountsDto {

    @Schema(
            description = "Account number of the customer",
            example = "1234567809"
    )
    @NotEmpty(message = "Account Number can not be a null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be 10 digits")
    private Long accountNumber;

    @Schema(
            description = "Account Type of the customer",
            example = "SAVING"
    )
    @NotEmpty(message = "account type can not be a null or empty")
    private String accountType;

    @Schema(
            description = "Branch Address of the customer",
            example = "123 abc road"
    )
    @NotEmpty(message = "Branch Address can not be a null or empty")
    @NotNull
    private String branchAddress;
}
