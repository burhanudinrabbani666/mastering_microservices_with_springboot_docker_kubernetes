package com.eazybytes.cards.dto;

import com.eazybytes.cards.constans.ErrorMessages;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CreateCardDto {
    @NotEmpty(message = ErrorMessages.EMPTY_MOBILE_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_MOBILE_NUMBER)
    private String mobileNumber;
}
