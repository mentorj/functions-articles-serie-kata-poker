package com.javaxpert.books.prodev.katas.poker;

import io.vavr.Tuple;
import io.vavr.Tuple2;
import io.vavr.control.Option;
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
        return targetHand.getCards()
                .groupBy(c->c.getRank())
                .filter((rank, cards) -> cards.size()==groupSize)
                .size()==nbOccurences?Option.of(returnedRank): Option.none();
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
        return targetHand.getCards()
                .groupBy(c->c.getColor())
                .filter((color, cards) ->cards.size()==5 )
                .size()==1? Option.of(HandRanking.FLUSH): Option.none();
    }

    public Option<HandRanking> evalForStraight(Hand targetHand) {

        boolean cardsInSequenceStandardSort = false;
        var ranksSorted = targetHand.getCards()
                .map(card -> card.getRank())
                .sortBy(rank -> rank.ordinal());
        cardsInSequenceStandardSort =  (ranksSorted.max().get().ordinal() - ranksSorted.min().get().ordinal() == 4);

        var ranksSortedWithAceGreatest = targetHand.getCards()
                .map(Card::getRank)
                .map( rank -> {
                    if(rank.equals( Rank.ACE)){
                        System.out.println("Ace detected changing value");
                        return Rank.KING.ordinal()+1;
                    }
                    else
                        return rank.ordinal();

                })
                ;
        var  cardsInSequenceAceGreatest = (ranksSortedWithAceGreatest.max().get() - ranksSortedWithAceGreatest.min().get())==4 ;
        return (cardsInSequenceStandardSort||cardsInSequenceAceGreatest) ? Option.of(HandRanking.STRAIGHT): Option.none();
    }

    public Option<HandRanking> evalForStraightFlush(Hand targetHand) {

        boolean sameColor = targetHand.getCards()
                .groupBy(Card::getColor)
                .filter((color, cards) -> cards.size()==5)
                .size()==1;
        boolean cardsInSequenceStandardSort = false;
        var ranksSorted = targetHand.getCards()
                .map(card -> card.getRank())
                .sortBy(rank -> rank.ordinal());
        cardsInSequenceStandardSort =  (ranksSorted.max().get().ordinal() - ranksSorted.min().get().ordinal() == 4);

        var ranksSortedWithAceGreatest = targetHand.getCards()
                .map(Card::getRank)
                .map( rank -> {
                    if(rank.equals( Rank.ACE)){
                        System.out.println("Ace detected changing value");
                        return Rank.KING.ordinal()+1;
                    }
                    else
                        return rank.ordinal();

                })
                ;
        var  cardsInSequenceAceGreatest = (ranksSortedWithAceGreatest.max().get() - ranksSortedWithAceGreatest.min().get())==4 ;

        System.out.println("straight  flush :  sameColor="+ sameColor + " Seq std sort= "+ cardsInSequenceStandardSort + "ace  greatest sort = "+ cardsInSequenceAceGreatest);
        return ((cardsInSequenceStandardSort||cardsInSequenceAceGreatest) && sameColor) ? Option.of(HandRanking.STRAIGHT_FLUSH): Option.none();
    }
}
