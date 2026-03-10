package com.javaxpert.books.prodev.katas.poker;

import io.vavr.control.Option;

public class HandChecker {
    public Option<HandRanking> evalHandForPair(Hand basicPairHand) {
        return filterCardsByColorAndGroupSize(basicPairHand,
                2,HandRanking.PAIR);
    }

    public Option<HandRanking> evalHandForThreeAKind(Hand threeOfAKindHand) {
        return filterCardsByColorAndGroupSize(threeOfAKindHand,
                3,HandRanking.THREE_OF_A_KIND);
    }

    public Option<HandRanking> evalHandForFourAkind(Hand targetHand) {
        return filterCardsByColorAndGroupSize(targetHand,4,HandRanking.FOUR_OF_A_KIND);
    }



    private Option<HandRanking>  filterCardsByColorAndGroupSize(Hand targetHand,int groupSize,HandRanking returnedRank) {
        return targetHand.getCards()
                .groupBy(c->c.getRank())
                .filter((rank, cards) -> cards.size()==groupSize)
                .size()==1?Option.of(returnedRank): Option.none();
    }

    public Option<HandRanking> evalHandFor2Pairs(Hand targetHand) {
        return targetHand.getCards()
                .groupBy(c->c.getRank())
                .filter((rank, cards) -> cards.size()==2)
                .size()==2?Option.of(HandRanking.DOUBLE_PAIR): Option.none();
    }
}
