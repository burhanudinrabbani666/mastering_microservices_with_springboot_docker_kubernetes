package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.common.ErrorMessages;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(name = "Account", description = "Schema to hold Account and account information")
public class AccountsDto {

    @Schema(description = "Account number of EazyBank account")
    @NotBlank(message = ErrorMessages.EMPTY_ACCOUNT_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_ACCOUNT_NUMBER)
    private Long accountNumber;

    @Schema(description = "Account number of EazyBank account", example = "Savings")
    @NotBlank(message = ErrorMessages.EMPTY_ACCOUNT_TYPE)
    private String accountType;

    @Schema(description = "branch address of EazyBank account", example = "123 New York")
    @NotBlank(message = ErrorMessages.EMPTY_BRANCH_ADDRESS)
    private String branchAddress;
}
