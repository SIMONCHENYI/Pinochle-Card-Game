package bid;

import ch.aplu.jcardgame.Card;

import java.util.*;
import pinochle.*;

public class TrumpSuitAnalyzer {
    // Counts the number of cards for each suit in the given hand
    public Map<String, Integer> countSuit(List<Card> hand) {
        Map<String, Integer> map = new HashMap<>();
        for (Card c : hand) {
            // Get the shorthand for the card's suit
            String suit = ((Suit) c.getSuit()).getSuitShortHand();
            map.put(suit, map.getOrDefault(suit, 0) + 1);
        }
        return map;
    }

    // Determines the suit with the highest count from the suit count map.
    public String majoritySuit(Map<String, Integer> suitCount) {
        // Find the maximum count value
        int max = Collections.max(suitCount.values());
        List<String> candidates = new ArrayList<>();
        // Collect all suits that have the maximum count
        for (Map.Entry<String, Integer> e : suitCount.entrySet()) {
            if (e.getValue() == max) candidates.add(e.getKey());
        }
        return candidates.get(new Random().nextInt(candidates.size()));
    }
}
