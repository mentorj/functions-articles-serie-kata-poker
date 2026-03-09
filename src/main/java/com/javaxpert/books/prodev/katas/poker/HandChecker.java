package com.javaxpert.books.prodev.katas.poker;

import io.vavr.control.Option;

public class HandChecker {
    public Option<HandRanking> evalHandForPair(Hand basicPairHand) {
        return  Option.of(HandRanking.PAIR);
    }
}
