package com.javaxpert.books.prodev.katas.poker;

import io.vavr.control.Option;

public class HandChecker {
    public Option<HandRanking> evalHandForPair(Hand basicPairHand) {
        return  basicPairHand.getCards()
                .groupBy(c -> c.getRank())
                .filter((rank, cards) -> cards.size()==2)
                .size()==1? Option.of(HandRanking.PAIR): Option.none();
    }
}
