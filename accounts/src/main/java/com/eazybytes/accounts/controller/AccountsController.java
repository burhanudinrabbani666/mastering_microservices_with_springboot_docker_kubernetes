package com.eazybytes.accounts.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IAccountsService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@RequiredArgsConstructor
@Validated
public class AccountsController {

    private final IAccountsService accountsService;

    @PostMapping(path = "/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
        this.accountsService.createAccount(customerDto);
        ResponseDto responseDto = new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> fetchAccountDetail(@RequestParam String mobileNumber) {
        CustomerDto customerDto = this.accountsService.fetchAccount(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(customerDto);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetail(@Valid @RequestBody CustomerDto customerDto) {
        HttpStatus statusCode = HttpStatus.INTERNAL_SERVER_ERROR;
        String statusCodeString = AccountsConstants.STATUS_500;
        String message = AccountsConstants.MESSAGE_500;

        boolean isUpdated = this.accountsService.updateCustomer(customerDto);
        if (isUpdated) {
            statusCode = HttpStatus.OK;
            statusCodeString = AccountsConstants.STATUS_200;
            message = AccountsConstants.MESSAGE_200;
        }

        return ResponseEntity.status(statusCode).body(new ResponseDto(statusCodeString, message));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccount(@RequestParam String mobileNumber) {
        HttpStatus statusCode = HttpStatus.INTERNAL_SERVER_ERROR;
        String statusCodeString = AccountsConstants.STATUS_500;
        String message = AccountsConstants.MESSAGE_500;

        boolean isDeleted = this.accountsService.deleteAccount(mobileNumber);
        if (isDeleted) {
            statusCode = HttpStatus.OK;
            statusCodeString = AccountsConstants.STATUS_200;
            message = AccountsConstants.MESSAGE_200;
        }

        return ResponseEntity.status(statusCode).body(new ResponseDto(statusCodeString, message));
    }

}
