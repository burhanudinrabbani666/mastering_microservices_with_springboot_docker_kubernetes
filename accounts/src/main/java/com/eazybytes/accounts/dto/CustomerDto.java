package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.common.ErrorMessages;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerDto {
    @NotBlank(message = ErrorMessages.EMPTY_NAME)
    @Size(min = 5, max = 100, message = ErrorMessages.INVALID_SIZE_NAME)
    private String name;

    @Email(message = ErrorMessages.INVALID_EMAIL)
    @NotBlank(message = ErrorMessages.EMPTY_EMAIL)
    @Size(min = 5, max = 100, message = ErrorMessages.INVALID_SIZE_EMAIL)
    private String email;

    @NotBlank(message = ErrorMessages.EMPTY_MOBILE_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_SIZE_MOBILE_NUMBER)
    private String mobileNumber;

    private AccountsDto accountsDto;
}
