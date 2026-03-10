package com.javaxpert.books.prodev.katas.poker;

import io.vavr.control.Option;

public class HandChecker {
    public Option<HandRanking> evalHandForPair(Hand basicPairHand) {
        return filterCardsByColorAndGroupSizeWithOccurences(basicPairHand,
                2,HandRanking.PAIR,1);
    }

    public Option<HandRanking> evalHandForThreeAKind(Hand threeOfAKindHand) {
        return filterCardsByColorAndGroupSizeWithOccurences(threeOfAKindHand,
                3,HandRanking.THREE_OF_A_KIND,1);
    }

    public Option<HandRanking> evalHandForFourAkind(Hand targetHand) {
        return filterCardsByColorAndGroupSizeWithOccurences(targetHand,4,HandRanking.FOUR_OF_A_KIND,1);
    }



    private Option<HandRanking> filterCardsByColorAndGroupSizeWithOccurences(Hand targetHand,
                                                                             int groupSize,
                                                                             HandRanking returnedRank,
                                                                             int nbOccurences) {
        return targetHand.getCards()
                .groupBy(c->c.getRank())
                .filter((rank, cards) -> cards.size()==groupSize)
                .size()==nbOccurences?Option.of(returnedRank): Option.none();
    }

    public Option<HandRanking> evalHandFor2Pairs(Hand targetHand) {
        return filterCardsByColorAndGroupSizeWithOccurences(targetHand,2,HandRanking.DOUBLE_PAIR,2);
    }
}
