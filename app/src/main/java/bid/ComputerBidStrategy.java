package bid;

import ch.aplu.jcardgame.Card;
import meld.MeldCalculate;
import pinochle.*;


import java.util.*;

public class ComputerBidStrategy implements BidStrategy {
    private final MeldCalculate meldCalculator;
    private final TrumpSuitAnalyzer suitAnalyzer = new TrumpSuitAnalyzer();
    private final SuitValueAnalyser valueAnalyser = new SuitValueAnalyser();

    public ComputerBidStrategy(MeldCalculate meldCalculator) {
        this.meldCalculator = meldCalculator;
    }

    public int nextBid(int lastBid, List<Card> hand, Suit trumpSuit) {
        // don't use the origin trumpSuit by spec
        // it uses the majority suit
        Map<String, Integer> suitCount = suitAnalyzer.countSuit(hand);
        String majority = suitAnalyzer.majoritySuit(suitCount);

        trumpSuit = Suit.of(majority);

        MeldResult mr = meldCalculator.calculateScore(hand, trumpSuit);
        int meldScore = mr.getScore();
        if (lastBid == 0) {
            return meldScore;
        } else {
            int majorityCount = suitCount.get(majority);
            int suitScore = valueAnalyser.suitTotalScore(hand, majority, trumpSuit);
            int ak10Score = valueAnalyser.AK10SuitTotalScore(hand, trumpSuit);
            int extra = Math.max(suitScore, ak10Score);
            int raise = (majorityCount >= 6) ? 20 : 10;
            int potentialBid = lastBid + raise;
            int limit = meldScore + extra;
            if (potentialBid < limit) {
                return raise;
            } else {
                return 0; // pass
            }
        }
    }
}
