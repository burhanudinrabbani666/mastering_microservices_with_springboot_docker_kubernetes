package com.eazybytes.cards.constans;

public class ErrorMessages {
    private ErrorMessages() {
    }

    // CARDS DTO EMPTY
    public static final String EMPTY_MOBILE_NUMBER = "Mobile Number can not be a null or empty";
    public static final String EMPTY_CARD_NUMBER = "Card Number can not be a null or empty";
    public static final String EMPTY_CARD_TYPE = "Card Type can not be a null or empty";

    // CARD DTO INVALID
    public static final String INVALID_MOBILE_NUMBER = "Mobile Number must be 10 digits";
    public static final String INVALID_CARD_NUMBER = "Card Number must be 12 digits";
    public static final String INVALID_TOTAL_LIMIT = "Total card limit should be greater than zero";
    public static final String INVALID_AMOUNT_USED = "Total amount used should be equal or greater than zero";
    public static final String INVALID_AVAILABLE_AMOUNT = "Total available amount should be equal or greater than zero";

    // CARD
    public static final String CARD_ALREADY_EXIST = "Card already exist";

}
