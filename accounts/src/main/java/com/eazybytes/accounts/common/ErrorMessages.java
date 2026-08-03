package com.eazybytes.accounts.common;

public class ErrorMessages {
    private ErrorMessages() {
    };

    public static final String MOBILE_NUMBER_ALREADY_EXIST = "Customer already registered with given mobile number: ";

    // CUSTOMER
    public static final String EMPTY_NAME = "Name can't be null or empty";
    public static final String EMPTY_EMAIL = "Email can't be null or empty";
    public static final String EMPTY_MOBILE_NUMBER = "mobileNumber can't be null or empty";
    public static final String INVALID_SIZE_NAME = "The length of customer name should be between 5 and 100";
    public static final String INVALID_SIZE_EMAIL = "The length of customer email should be between 5 and 100";
    public static final String INVALID_EMAIL = "Email address should be a valid value";
    public static final String INVALID_SIZE_MOBILE_NUMBER = "mobileNumber must be 10 digits";

    // CUSTOMER
    public static final String EMPTY_ACCOUNT_NUMBER = "accountNumber can't be null or empty";
    public static final String EMPTY_ACCOUNT_TYPE = "accountType can't be null or empty";
    public static final String EMPTY_BRANCH_ADDRESS = "mobileNumber can't be null or empty";
    public static final String INVALID_ACCOUNT_NUMBER = "accountNumber must be 10 digits";

}
