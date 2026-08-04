package com.eazybytes.cards.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eazybytes.cards.entity.Card;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

}
