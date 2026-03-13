package com.javaxpert.books.prodev.katas.poker;

import io.vavr.Function1;
import io.vavr.Predicates;
import io.vavr.Tuple;
import io.vavr.Tuple2;
import io.vavr.collection.List;
import io.vavr.control.Option;

import java.util.Comparator;
import java.util.function.Predicate;

import static io.vavr.API.*;
import static io.vavr.Patterns.$Tuple2;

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
        return matchGroupingConstraints(targetHand,
                Card::getRank,
                groupSize,
                nbOccurences)?Option.of(returnedRank): Option.none();
    }

    public Option<HandRanking> evalHandFor2Pairs(Hand targetHand) {
        return filterCardsByColorAndGroupSizeWithOccurences(targetHand,2,HandRanking.DOUBLE_PAIR,2);
    }

    public Option<HandRanking> evalHandForFull(Hand targetHand) {
        HandChecker checker = new HandChecker();
        var eval1 = checker.evalHandForPair(targetHand);
        var eval2 = checker.evalHandForThreeAKind(targetHand);
        Tuple2<Option<HandRanking>,Option<HandRanking>> result = Tuple.of(eval1, eval2);
        return Match(result).of(
                Case($Tuple2($(Some(HandRanking.PAIR)), $(Some(HandRanking.THREE_OF_A_KIND))), Option.of(HandRanking.FULL_HOUSE)),
                        Case($(), Option.none())
                );
    }

    public Option<HandRanking> evalHandForFlush(Hand targetHand) {
        return haveSameColor(targetHand) && !cardsInARaw(targetHand) ? Option.of(HandRanking.FLUSH): Option.none();
    }

    public Option<HandRanking> evalForStraight(Hand targetHand) {

        return cardsInARaw(targetHand) && !haveSameColor(targetHand) ? Option.of(HandRanking.STRAIGHT): Option.none();
    }

    public Option<HandRanking> evalForStraightFlush(Hand targetHand) {
        return (cardsInARaw(targetHand) && haveSameColor(targetHand)) ? Option.of(HandRanking.STRAIGHT_FLUSH): Option.none();
    }

    public Option<HandRanking> evalForHighCard(Hand targetHand) {
        HandChecker checker = new HandChecker();
        boolean isNotFlushOrStrait = !checker.haveSameColor(targetHand) && !checker.cardsInARaw(targetHand) ;

        boolean doesNotContainMultipleRanks = matchGroupingConstraints(targetHand,
                Card::getRank,
                1,
                5);


        return isNotFlushOrStrait && doesNotContainMultipleRanks?Option.of(HandRanking.HIGH_CARD): Option.none();
    }

    /**
     * the main function for checker, returns the real value for the given  hand
     * calls all combo evaluation functions & return the only one containing a Some
     * @param targetHand, hand to evaluate
     * @return HandRanking, value of the provided hand
     */
    public HandRanking evaluateHand(Hand targetHand) {
        List<Function1<Hand,Option<HandRanking>>> evalFunctions = List.of(
                this::evalHandForPair,
                this::evalHandForFlush,
                this::evalHandForFull,
                this::evalHandForThreeAKind,
                this::evalHandForFourAkind,
                this::evalForHighCard,
                this::evalHandFor2Pairs,
                this::evalForStraight,
                this::evalForStraightFlush
        );
        return evalFunctions.map(fn -> fn.apply(targetHand))
                .filter(Option::isDefined)
                .get(0)
                .get();

    }

    private boolean matchGroupingConstraints(
            Hand targetHand,
            Function1<Card,Groupable> groupingFunction,
            int targetGroupSize,
            int numberOccurences) {
        return targetHand.getCards()
                .groupBy(groupingFunction)
                .filter(groupableListTuple2 -> groupableListTuple2._2().size()==targetGroupSize)
                .size()==numberOccurences;
    }

    private boolean haveSameColor(Hand targetHand) {
        return matchGroupingConstraints(targetHand, Card::getColor, 5, 1);
    }

    private boolean cardsInSequence(List<Integer> listRanks){
        return listRanks.max().get()-listRanks.min().get()==4;
    }

    private final Function1<List<Card>,List<Integer>> mapCardsToIntsAceLowest =
            (cards -> cards.map(card -> card.getRank().ordinal()) );

    private final Function1<List<Card>,List<Integer>> mapCardsToIntsAceGreatest =
            (cards -> cards.map(Card::getRank)
                    .map( rank -> {
                        if(rank.equals( Rank.ACE)){
                            return Rank.KING.ordinal()+1;
                        }
                        else
                            return rank.ordinal();
                    }));

    private boolean cardsInARaw(Hand targetHand) {
        var ranksSorted = mapCardsToIntsAceLowest.apply(targetHand.getCards());
        var cardsInSequenceStandardSort =  cardsInSequence((ranksSorted));
        var ranksSortedWithAceGreatest = mapCardsToIntsAceGreatest.apply(targetHand.getCards());
        var  cardsInSequenceAceGreatest = cardsInSequence(ranksSortedWithAceGreatest);
        return cardsInSequenceAceGreatest|| cardsInSequenceStandardSort;
    }
}
