package Player;

import HandRankings.*;

import static HandRankings.Flush.isFlush;
import static HandRankings.FourOfAKind.isFourOfAKind;
import static HandRankings.FullHouse.isFullHouse;
import static HandRankings.OnePair.isOnePair;
import static HandRankings.RoyalFlush.isRoyalFlush;
import static HandRankings.Straight.isStraight;
import static HandRankings.StraightFlush.isStraightFlush;
import static HandRankings.ThreeOfAKind.isThreeOfAKind;
import static HandRankings.TwoPair.isTwoPair;

public class PokerHand {
    private String cards;
    private int[] manyOfSuites ;
    private int[] manyOfValues ;


    public PokerHand(String cards) {
        this.cards = cards;
        this.manyOfSuites = TypeOfCards.howManySameSuites(cards);
        this.manyOfValues = TypeOfCards.howManySameValues(cards);
    }

    public String getCards() {
        return cards;
    }

    public void setCards(String cards) {
        this.cards = cards;
    }

    public int[] getManyOfSuites() {
        return manyOfSuites;
    }

    public int[] getManyOfValues() {
        return manyOfValues;
    }

    public String compareWith(PokerHand hand) {
        if (hand.getStatus() > this.getStatus()){
            return "Loss";
        } else if (hand.getStatus() < this.getStatus()){
            return "Win";
        }
        if(getHighCard(hand, this).equals(this.cards)){
            return "Win";
        } else if(getHighCard(hand, this).equals(hand.cards)){
            return "Loss";
        } else {
            return "Tie";
        }

    }

    public int getStatus() {
        if(isRoyalFlush(manyOfSuites, manyOfValues)) {
            return 10;
        } else if (isStraightFlush(manyOfSuites, manyOfValues)) {
            return 9;
        } else if (isFourOfAKind( manyOfValues)) {
            return 8;
        } else if (isFullHouse( manyOfValues)) {
            return 7;
        } else if (isFlush(manyOfSuites)) {
            return 6;
        } else if (isStraight( manyOfValues)) {
            return 5;
        } else if (isThreeOfAKind( manyOfValues)) {
            return 4;
        } else if (isTwoPair(manyOfValues)) {
            return 3;
        } else if (isOnePair( manyOfValues)) {
            return 2;
        } else {
            return 1;
        }
    }

    public static String getHighCard(PokerHand hand1, PokerHand hand2) {
        int status = hand1.getStatus();

        if(status == 9){
            return getHighCardName(hand1, hand2);
        } else if (status == 8){
            if (FourOfAKind.getFourOfAKindKicker(hand1.getManyOfValues())
                    > FourOfAKind.getFourOfAKindKicker(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if (FourOfAKind.getFourOfAKindKicker(hand1.getManyOfValues())
                    < FourOfAKind.getFourOfAKindKicker(hand2.getManyOfValues())){
                return hand2.getCards();
            } else {
                return "Tie";
            }
        } else if (status == 7) {
            if (FullHouse.getThreeOfAKindValue(hand1.getManyOfValues())
                    > FullHouse.getThreeOfAKindValue(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if (FullHouse.getThreeOfAKindValue(hand1.getManyOfValues())
                    < FullHouse.getThreeOfAKindValue(hand2.getManyOfValues())) {
                return hand2.getCards();
            } else if (FullHouse.getPairValue(hand1.getManyOfValues())
                    > FullHouse.getPairValue(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if (FullHouse.getPairValue(hand1.getManyOfValues())
                    < FullHouse.getPairValue(hand2.getManyOfValues())){
                return hand2.getCards();
            } else {
                return "Tie";
            }
        } else if (status == 6){
            return getHighCardName(hand1, hand2);
        } else if (status == 5){
            return getHighCardName(hand1, hand2);
        } else if (status == 4) {
            if(ThreeOfAKind.getThreeOfAKindValue(hand1.getManyOfValues())
                    > ThreeOfAKind.getThreeOfAKindValue(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if(ThreeOfAKind.getThreeOfAKindValue(hand1.getManyOfValues())
                    < ThreeOfAKind.getThreeOfAKindValue(hand2.getManyOfValues())){
                return hand2.getCards();
            } else {
                return "Tie";
            }
        } else if (status == 3) {
            if(TwoPair.getHighestPairValue(hand1.getManyOfValues())
                    > TwoPair.getHighestPairValue(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if(TwoPair.getHighestPairValue(hand1.getManyOfValues())
                    < TwoPair.getHighestPairValue(hand2.getManyOfValues())){
                return hand2.getCards();
            } else if(TwoPair.getLowestPairValue(hand1.getManyOfValues())
                    > TwoPair.getLowestPairValue(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if(TwoPair.getLowestPairValue(hand1.getManyOfValues())
                    < TwoPair.getLowestPairValue(hand2.getManyOfValues())){
                return hand2.getCards();
            } else {
                return "Tie";
            }
        } else if (status == 2) {
            if(OnePair.getPairValue(hand1.getManyOfValues())
                    > OnePair.getPairValue(hand2.getManyOfValues())){
                return hand1.getCards();
            } else if(OnePair.getPairValue(hand1.getManyOfValues())
                    < OnePair.getPairValue(hand2.getManyOfValues())){
                return hand2.getCards();
            } else {
                return "Tie";
            }
        } else {
            return getHighCardName(hand1, hand2);
        }


    }

    public static String getHighCardName(PokerHand hand1, PokerHand hand2) {
        int highCard1 = HighCard.getHighCard(hand1.getManyOfValues());
        int highCard2 = HighCard.getHighCard(hand2.getManyOfValues());

        if(highCard1>highCard2){
            return hand1.getCards();
        } else if(highCard1<highCard2){
            return hand2.getCards();
        } else {
            return "Tie";
        }
    }
}
