package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.common.ErrorMessages;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class AccountsDto {
    @NotBlank(message = ErrorMessages.EMPTY_MOBILE_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_SIZE_MOBILE_NUMBER)
    private Long accountNumber;

    @NotBlank(message = ErrorMessages.EMPTY_ACCOUNT_TYPE)
    private String accountType;

    @NotBlank(message = ErrorMessages.EMPTY_BRANCH_ADDRESS)
    private String branchAddress;
}
