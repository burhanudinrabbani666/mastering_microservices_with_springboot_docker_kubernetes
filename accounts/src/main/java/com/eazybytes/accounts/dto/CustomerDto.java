package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.common.ErrorMessages;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name = "Customer", description = "Schema to hold Customer and account information")
public class CustomerDto {

    @Schema(description = "Name of customer", example = "Burhanudin rabani")
    @NotBlank(message = ErrorMessages.EMPTY_NAME)
    @Size(min = 5, max = 100, message = ErrorMessages.INVALID_SIZE_NAME)
    private String name;

    @Schema(description = "Email address of customer", example = "bani@exampl.io")
    @Email(message = ErrorMessages.INVALID_EMAIL)
    @NotBlank(message = ErrorMessages.EMPTY_EMAIL)
    @Size(min = 5, max = 100, message = ErrorMessages.INVALID_SIZE_EMAIL)
    private String email;

    @Schema(description = "mobile number of customer", example = "0967937252")
    @NotBlank(message = ErrorMessages.EMPTY_MOBILE_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_SIZE_MOBILE_NUMBER)
    private String mobileNumber;

    @Schema(description = "Account detail of customer")
    private AccountsDto accountsDto;
}
