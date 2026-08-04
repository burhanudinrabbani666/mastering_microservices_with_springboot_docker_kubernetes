package com.eazybytes.cards.service;

import com.eazybytes.cards.entity.Card;

public interface ICardService {
    void createCard(String mobileNumber);

    Card fetchCardByMobileNumber(String mobileNumber);
}
