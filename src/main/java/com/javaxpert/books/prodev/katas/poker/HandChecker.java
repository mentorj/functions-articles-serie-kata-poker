package com.javaxpert.books.prodev.katas.poker;

import io.vavr.control.Option;

public class HandChecker {
    public Option<HandRanking> evalHandForPair(Hand basicPairHand) {
        return  basicPairHand.getCards()
                .groupBy(c -> c.getRank())
                .filter((rank, cards) -> cards.size()==2)
                .size()==1? Option.of(HandRanking.PAIR): Option.none();
    }

    public Option<HandRanking> evalHandForThreeAKind(Hand threeOfAKindHand) {
        return threeOfAKindHand.getCards()
                .groupBy(c->c.getRank())
                .filter((rank, cards) -> cards.size()==3)
                .size()==1 ?Option.of(HandRanking.THREE_OF_A_KIND) : Option.none();
    }
}
