package com.eazybytes.cards.dto;

import com.eazybytes.cards.constans.ErrorMessages;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class CardDto {
    @NotEmpty(message = ErrorMessages.EMPTY_MOBILE_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_MOBILE_NUMBER)
    private String mobileNumber;

    @NotEmpty(message = ErrorMessages.EMPTY_CARD_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{12})", message = ErrorMessages.INVALID_CARD_NUMBER)
    private String cardNumber;

    @NotEmpty(message = ErrorMessages.EMPTY_CARD_TYPE)
    private String cardType;

    @Positive(message = ErrorMessages.INVALID_TOTAL_LIMIT)
    private int totalLimit;

    @PositiveOrZero(message = ErrorMessages.INVALID_AMOUNT_USED)
    private int amountUsed;

    @PositiveOrZero(message = ErrorMessages.INVALID_AVAILABLE_AMOUNT)
    private int availableAmount;
}
