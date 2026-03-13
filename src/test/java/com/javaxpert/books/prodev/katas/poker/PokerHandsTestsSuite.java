package com.javaxpert.books.prodev.katas.poker;


import io.vavr.control.Option;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static io.vavr.API.Some;
import static org.assertj.vavr.api.VavrAssertions.assertThat;

/**
 * tests suite for poker hands evaluation
 * @author deadbrain
 */
public class PokerHandsTestsSuite {
    private static final List<Card> fooCards= new ArrayList<>(5);
    private  static Hand fooHand;

    private static final  List<Card> basicPair = new ArrayList<>(5);
    private static Hand basicPairHand;

    private static final List<Card> twoPairs = new ArrayList<>(5);
    private static Hand twoPairsHand;

    private static final List<Card> threeOfAKind = new ArrayList<>(5);
    private static Hand threeOfAKindHand;

    private static final List<Card> fourOfAKind = new ArrayList<>(5);
    private static Hand fourAKindHand;


    private static final List<Card> fullHouse = new ArrayList<>(5);
    private static Hand fullHouseHand;


    private static final List<Card> flush = new ArrayList<>(5);
    private static Hand flushHand;

    private static final List<Card> straight = new ArrayList<>(5);
    private static Hand straightHand;

    private static final List<Card> spadeStraight = new ArrayList<>(5);
    private static Hand spadeStraightHand;

    private static final List<Card> royalFlush = new ArrayList<>(5);
    private static Hand royalFlushHand;

    private static final List<Card> straightWithAceHigherCard = new ArrayList<>(5);
    private static Hand straightWithAceHigherCardHand;

    @BeforeAll
    static void setupTests(){
        fooCards.add(new Card(Rank.FIVE,Color.DIAMOND));
        fooCards.add(new Card(Rank.SEVEN,Color.DIAMOND));
        fooCards.add(new Card(Rank.SIX,Color.HEART));
        fooCards.add(new Card(Rank.EIGHT,Color.DIAMOND));
        fooCards.add(new Card(Rank.QUEEN,Color.HEART));
        fooHand=new Hand(fooCards);

        basicPair.add(new Card(Rank.QUEEN,Color.HEART));
        basicPair.add(new Card(Rank.QUEEN,Color.SPADE));
        basicPair.add(new Card(Rank.FOUR,Color.SPADE));
        basicPair.add(new Card(Rank.FIVE,Color.SPADE));
        basicPair.add(new Card(Rank.KING,Color.HEART));
        basicPairHand=new Hand(basicPair);

        twoPairs.add(new Card(Rank.FIVE,Color.SPADE));
        twoPairs.add(new Card(Rank.FIVE,Color.HEART));
        twoPairs.add(new Card(Rank.SIX,Color.HEART));
        twoPairs.add(new Card(Rank.SIX,Color.SPADE));
        twoPairs.add(new Card(Rank.TWO,Color.TREFLE));
        twoPairsHand=new Hand(twoPairs);

        threeOfAKind.add(new Card(Rank.NINE,Color.SPADE));
        threeOfAKind.add(new Card(Rank.NINE,Color.HEART));
        threeOfAKind.add(new Card(Rank.NINE,Color.DIAMOND));
        threeOfAKind.add(new Card(Rank.FOUR,Color.SPADE));
        threeOfAKind.add(new Card(Rank.JACK,Color.TREFLE));
        threeOfAKindHand = new Hand(threeOfAKind);

        fourOfAKind.add(new Card(Rank.JACK,Color.TREFLE));
        fourOfAKind.add(new Card(Rank.JACK,Color.SPADE));
        fourOfAKind.add(new Card(Rank.JACK,Color.DIAMOND));
        fourOfAKind.add(new Card(Rank.JACK,Color.HEART));
        fourOfAKind.add(new Card(Rank.ACE,Color.TREFLE));
        fourAKindHand=new Hand(fourOfAKind);


        fullHouse.add(new Card(Rank.NINE,Color.TREFLE));
        fullHouse.add(new Card(Rank.NINE,Color.HEART));
        fullHouse.add(new Card(Rank.NINE,Color.SPADE));
        fullHouse.add(new Card(Rank.KING,Color.TREFLE));
        fullHouse.add(new Card(Rank.KING,Color.SPADE));
        fullHouseHand=new Hand(fullHouse);

        flush.add(new Card(Rank.SEVEN,Color.TREFLE));
        flush.add(new Card(Rank.EIGHT,Color.TREFLE));
        flush.add(new Card(Rank.NINE,Color.TREFLE));
        flush.add(new Card(Rank.TEN,Color.TREFLE));
        flush.add(new Card(Rank.QUEEN,Color.TREFLE));
        flushHand=new Hand(flush);

        straight.add(new Card(Rank.SEVEN,Color.TREFLE));
        straight.add(new Card(Rank.EIGHT,Color.SPADE));
        straight.add(new Card(Rank.NINE,Color.TREFLE));
        straight.add(new Card(Rank.TEN,Color.HEART));
        straight.add(new Card(Rank.JACK,Color.DIAMOND));
        straightHand=new Hand(straight);

        straightWithAceHigherCard.add(new Card(Rank.TEN,Color.TREFLE));
        straightWithAceHigherCard.add(new Card(Rank.JACK,Color.HEART));
        straightWithAceHigherCard.add(new Card(Rank.QUEEN,Color.TREFLE));
        straightWithAceHigherCard.add(new Card(Rank.KING,Color.TREFLE));
        straightWithAceHigherCard.add(new Card(Rank.ACE,Color.TREFLE));
        straightWithAceHigherCardHand=new Hand(straightWithAceHigherCard);

        spadeStraight.add(new Card(Rank.FIVE,Color.SPADE));
        spadeStraight.add(new Card(Rank.SIX,Color.SPADE));
        spadeStraight.add(new Card(Rank.SEVEN,Color.SPADE));
        spadeStraight.add(new Card(Rank.EIGHT,Color.SPADE));
        spadeStraight.add(new Card(Rank.NINE,Color.SPADE));
        spadeStraightHand=new Hand(spadeStraight);

        royalFlush.add(new Card(Rank.ACE,Color.TREFLE));
        royalFlush.add(new Card(Rank.KING,Color.TREFLE));
        royalFlush.add(new Card(Rank.QUEEN,Color.TREFLE));
        royalFlush.add(new Card(Rank.JACK,Color.TREFLE));
        royalFlush.add(new Card(Rank.TEN,Color.TREFLE));
        royalFlushHand=new Hand(royalFlush);
    }

    @Test
    void whenEvaluatingForPairGivenBasicPairHandThenAPairShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForPair(basicPairHand))
                .isEqualTo(Option.of(HandRanking.PAIR));
    }

    @Test
    void whenEvaluatingForPairGivenHighCardHandThenNoPairShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForPair(fooHand))
                .isNotEqualTo(Some(HandRanking.PAIR));
    }

    @Test
    void whenEvaluatingForPairGivenThreeOfKindHandThenNoPairShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForPair(threeOfAKindHand))
                .isNotEqualTo(Some(HandRanking.PAIR));
    }

    @Test
    void whenEvaluatingForThreeOfAkindGivenHandWithThreeOfAKindThenAThreedOfAkindShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(
                checker.evalHandForThreeAKind(threeOfAKindHand))
                .isEqualTo(Option.of(HandRanking.THREE_OF_A_KIND));
    }

    @Test
    void whenEvaluatingForThreeOfAkindGivenHandWithoutThreeOfAKindThenAThreedOfAkindShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(
                        checker.evalHandForThreeAKind(fooHand))
                .isNotEqualTo(Option.of(HandRanking.THREE_OF_A_KIND));
    }

    @Test
    void whenEvaluatingFourAKindGivenHandWithFourAKindThenAFourKindShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForFourAkind(fourAKindHand))
                .isEqualTo(Option.of(HandRanking.FOUR_OF_A_KIND));
    }

    @Test
    void whenEvaluatingFourAKindGivenHandWithoutFourAKindThenAFourKindShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForFourAkind(fooHand))
                .isNotEqualTo(Option.of(HandRanking.FOUR_OF_A_KIND));
    }

    @Test
    void whenEvaluatingDoublePairsGivenHandWith2PairsThen2PairsShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandFor2Pairs(twoPairsHand))
                .isEqualTo(Some(HandRanking.DOUBLE_PAIR));
    }


    @Test
    void whenEvaluatingDoublePairsGivenHandWithout2PairsThen2PairsShouldNotBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandFor2Pairs(basicPairHand))
                .isNotEqualTo(Some(HandRanking.DOUBLE_PAIR));
    }

    @Test
    void whenEvaluatingForFullGivenHandWithFullCardsThenFullHandShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForFull(fullHouseHand))
                .isEqualTo(Some(HandRanking.FULL_HOUSE));
    }


    @Test
    void whenEvaluatingForFullGivenHandWithoutFullCardsThenFullHandShouldNotBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForFull(fooHand))
                .isNotEqualTo(Some(HandRanking.FULL_HOUSE));
        assertThat(checker.evalHandForFull(twoPairsHand))
                .isNotEqualTo(Some(HandRanking.FULL_HOUSE));
    }

    @Test
    void whenEvaluationForFlushGivenHandWithFlushThenFlushShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForFlush(flushHand))
                .isEqualTo(Some(HandRanking.FLUSH));
    }

    @Test
    void whenEvaluationForFlushGivenHandWithoutFlushThenFlushShouldNotBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalHandForFlush(fooHand))
                .isNotEqualTo(Some(HandRanking.FLUSH));
        assertThat(checker.evalHandForFlush(twoPairsHand))
                .isNotEqualTo(Some(HandRanking.FLUSH));
    }

    @Test
    void whenEvaluatingForStraightGivenABasicStraightThenStraightShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalForStraight(straightHand))
                .isEqualTo(Some(HandRanking.STRAIGHT));
    }

    @Test
    void whenEvaluatingForStraightGivenAStraightWithAceAsHighCardThenStraightShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalForStraight(straightWithAceHigherCardHand))
                .isEqualTo(Some(HandRanking.STRAIGHT));
    }

    @Test
    void whenEvaluatingStraightFlushGivenAStraightFlushThenStraightFlushShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalForStraightFlush(spadeStraightHand))
                .isEqualTo(Some(HandRanking.STRAIGHT_FLUSH));
    }

    @Test
    void whenEvaluatingStraightFlushGivenAStraightFlushThenStraightFlushShouldNotBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalForStraightFlush(straightWithAceHigherCardHand))
                .isNotEqualTo(Some(HandRanking.STRAIGHT_FLUSH));
    }

    @Test
    void whenEvaluatingForHighCardGivenAHighCardThenHighCardShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalForHighCard(fooHand))
                .isEqualTo(Some(HandRanking.HIGH_CARD));
    }

    @Test
    void whenEvaluatingForHighCardGivenHandWithDifferentComboThenNoHighCardShoudBeDetected(){
        HandChecker checker = new HandChecker();
        // TODO : completes the list...some combos  are missing
        io.vavr.collection.List<Hand> candidatesHands = io.vavr.collection.List.of(
                straightHand,straightWithAceHigherCardHand,spadeStraightHand,basicPairHand,twoPairsHand
        );
        var checkResults = candidatesHands.map(checker::evalForHighCard);
        assertThat(checkResults)
                .filteredOn(Option::isDefined)
                .size()
                .isEqualTo(0);
    }

    @Test
    void whenEvaluatingGivenAHandWithHighCardThenHighCardShouldBeDetected(){
        HandChecker checker = new HandChecker();
        assertThat(checker.evalForHighCard(fooHand)).isDefined();
    }

    @Test
    void whenEvaluatingGivenAHandWithoutHighCardThenNoHighCardShouldBeDetected(){
        HandChecker checker = new HandChecker();
        io.vavr.collection.List<Hand> candidatesHands = io.vavr.collection.List.of(
                straightHand,straightWithAceHigherCardHand,spadeStraightHand,basicPairHand,twoPairsHand
        );
        var checkResults = candidatesHands.map(checker::evaluateHand);
        assertThat(checkResults)
                .doesNotContain(HandRanking.HIGH_CARD);

    }
}
