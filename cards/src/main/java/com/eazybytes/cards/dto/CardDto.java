package com.eazybytes.cards.dto;

import com.eazybytes.cards.constans.ErrorMessages;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
@Schema(name = "Cards", description = "Schema to hold Card information")
public class CardDto {
    @NotEmpty(message = ErrorMessages.EMPTY_MOBILE_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{10})", message = ErrorMessages.INVALID_MOBILE_NUMBER)
    @Schema(description = "Mobile Number of Customer", example = "4354437687")
    private String mobileNumber;

    @NotEmpty(message = ErrorMessages.EMPTY_CARD_NUMBER)
    @Pattern(regexp = "(^$|[0-9]{12})", message = ErrorMessages.INVALID_CARD_NUMBER)
    @Schema(description = "Card Number of the customer", example = "100646930341")
    private String cardNumber;

    @NotEmpty(message = ErrorMessages.EMPTY_CARD_TYPE)
    @Schema(description = "Type of the card", example = "Credit Card")
    private String cardType;

    @Positive(message = ErrorMessages.INVALID_TOTAL_LIMIT)
    @Schema(description = "Total amount limit available against a card", example = "100000")
    private int totalLimit;

    @PositiveOrZero(message = ErrorMessages.INVALID_AMOUNT_USED)
    @Schema(description = "Total amount used by a Customer", example = "1000")
    private int amountUsed;

    @PositiveOrZero(message = ErrorMessages.INVALID_AVAILABLE_AMOUNT)
    @Schema(description = "Total available amount against a card", example = "90000")
    private int availableAmount;
}
