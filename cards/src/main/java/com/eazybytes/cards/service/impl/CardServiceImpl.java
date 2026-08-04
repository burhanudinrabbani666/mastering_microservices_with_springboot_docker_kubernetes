package com.eazybytes.cards.service.impl;

import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.eazybytes.cards.constans.CardsConstants;
import com.eazybytes.cards.entity.Card;
import com.eazybytes.cards.repositry.CardRepository;
import com.eazybytes.cards.service.ICardService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements ICardService {
    private final CardRepository cardRepository;

    @Override
    public void createCard(String mobileNumber) {
        Optional<Card> existCard = this.cardRepository.findByMobileNumber(mobileNumber);
        if (existCard.isPresent()) {
            throw new RuntimeException();
        }
        this.cardRepository.save(this.createNewCard(mobileNumber));
    }

    @Override
    public Card fetchCardByMobileNumber(String mobileNumber) {
        Card card = this.cardRepository.findByMobileNumber(mobileNumber).orElseThrow(() -> new RuntimeException());
        return card;
    }

    private Card createNewCard(String mobileNumber) {
        Card newCard = new Card();
        Long randomNumber = 100000000000L + new Random().nextInt(900000000);

        newCard.setCardNumber(Long.toString(randomNumber));
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setMobileNumber(mobileNumber);
        newCard.setAmountUsed(0);
        newCard.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);

        return newCard;
    }

}
