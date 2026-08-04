package com.eazybytes.cards.controller;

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

import com.eazybytes.cards.constans.CardsConstants;
import com.eazybytes.cards.constans.ErrorMessages;
import com.eazybytes.cards.dto.CardDto;
import com.eazybytes.cards.dto.ResponseDto;
import com.eazybytes.cards.entity.Card;
import com.eazybytes.cards.service.ICardService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@RequiredArgsConstructor
@Validated
public class CardController {

    private final ICardService cardService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(
            @Valid @RequestParam @Pattern(regexp = CardsConstants.REGEX_PHONE_NUMBER, message = ErrorMessages.INVALID_MOBILE_NUMBER) String mobileNumber) {
        this.cardService.createCard(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(
                CardsConstants.STATUS_201, CardsConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<CardDto> fetchCardDetailsByMobileNumber(
            @Valid @RequestParam @Pattern(regexp = CardsConstants.REGEX_PHONE_NUMBER, message = ErrorMessages.INVALID_MOBILE_NUMBER) String mobileNumber) {
        CardDto card = this.cardService.fetchCardByMobileNumber(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(card);
    }

    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateCard(@Valid @RequestBody CardDto cardDto) {
        boolean isUpdated = this.cardService.updateCard(cardDto);
        HttpStatus statusCode = isUpdated ? HttpStatus.OK : HttpStatus.EXPECTATION_FAILED;
        String statusCodeString = isUpdated ? CardsConstants.STATUS_200 : CardsConstants.MESSAGE_417_UPDATE;
        String message = isUpdated ? CardsConstants.MESSAGE_200 : CardsConstants.MESSAGE_417_UPDATE;

        return ResponseEntity.status(statusCode).body(new ResponseDto(statusCodeString, message));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCard(
            @Valid @RequestParam @Pattern(regexp = CardsConstants.REGEX_PHONE_NUMBER, message = ErrorMessages.INVALID_MOBILE_NUMBER) String mobileNumber) {
        boolean isDeleted = this.cardService.deleteCard(mobileNumber);
        HttpStatus statusCode = isDeleted ? HttpStatus.OK : HttpStatus.EXPECTATION_FAILED;
        String statusCodeString = isDeleted ? CardsConstants.STATUS_200 : CardsConstants.MESSAGE_417_DELETE;
        String message = isDeleted ? CardsConstants.MESSAGE_200 : CardsConstants.MESSAGE_417_DELETE;

        return ResponseEntity.status(statusCode).body(new ResponseDto(statusCodeString, message));
    }
}
