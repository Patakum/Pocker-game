import HandRankings.OnePair;
import HandRankings.RoyalFlush;
import HandRankings.TwoPair;
import HandRankings.TypeOfCards;
import Player.PokerHand;

public class Main {
    public static void main(String[] args) {
        PokerHand t1 = new PokerHand("2H 2D 3D 3H 4D");
        PokerHand t2 = new PokerHand("TH JH QH KH AC");

        System.out.println(t2.compareWith(t1));
    }
}