package discard;

import ch.aplu.jcardgame.Card;

import java.util.*;
import java.util.stream.Collectors;
import pinochle.*;

public class ComputerDiscardStrategy implements DiscardStrategy {
    // Group cards in hand by suit shorthand
    @Override
    public List<Card> discard(List<Card> handCards, String trumpSuit) {
        Map<String, List<Card>> suitMap = new HashMap<>();
        for (Card c : handCards) {
            String suit = ((Suit) c.getSuit()).getSuitShortHand();
            suitMap.computeIfAbsent(suit, k -> new ArrayList<>()).add(c);
        }

        String trump = trumpSuit;
        List<Card> discardCandidates = new ArrayList<>();

        // Get suits that are NOT the trump, sorted by increasing number of cards
        List<String> nonTrumpSuits = suitMap.keySet().stream()
                .filter(s -> !s.equals(trump))
                .sorted(Comparator.comparingInt(s -> suitMap.get(s).size()))
                .collect(Collectors.toList());

        // Add cards from non-trump suits, starting with the suits with fewer cards
        for (String suit : nonTrumpSuits) {
            List<Card> suitCards = suitMap.get(suit);
            if (suitCards != null) {
                suitCards.sort(Comparator.comparingInt(c -> ((Rank) c.getRank()).getRankCardValue()));
                discardCandidates.addAll(suitCards);
            }
        }

        // If not enough discard candidates yet, include trump suit cards (lowest value first)
        if (discardCandidates.size() < 12) {
            List<Card> trumpCards = suitMap.getOrDefault(trump, new ArrayList<>());
            trumpCards.sort(Comparator.comparingInt(c -> ((Rank) c.getRank()).getRankCardValue()));
            discardCandidates.addAll(trumpCards);
        }

        return discardCandidates.subList(0, 12);
    }
}
