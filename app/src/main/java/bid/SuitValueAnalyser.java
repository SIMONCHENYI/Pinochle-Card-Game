package bid;

import ch.aplu.jcardgame.Card;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import pinochle.*;
public class SuitValueAnalyser {
    // Helper class used to analyse suit frequencies
    private final TrumpSuitAnalyzer analyzer = new TrumpSuitAnalyzer();

    // Calculates the total score of cards in the hand that belong to the specified suit.
    public int suitTotalScore(List<Card> hand, String suit, Suit trumpSuit) {
        int sum = 0;
        for (Card c : hand) {
            if (((Suit) c.getSuit()).getSuitShortHand().equals(suit)) {
                sum += ((Rank) c.getRank()).getScoreValue(trumpSuit.equalValue((Suit) c.getSuit()));
            }
        }
        return sum;
    }

    // Calculates the total score for the suit that contains the most A, K, or 10 cards in the hand.
    public int AK10SuitTotalScore(List<Card> hand, Suit trumpSuit) {
        List<Card> AK10 = new ArrayList<>();
        for (Card c : hand) {
            Rank r = (Rank) c.getRank();
            if (r == Rank.ACE || r == Rank.TEN || r == Rank.KING)
                AK10.add(c);
        }
        Map<String, Integer> suitCount = analyzer.countSuit(AK10);
        String majority = analyzer.majoritySuit(suitCount);
        return suitTotalScore(hand, majority, trumpSuit);
    }
}
