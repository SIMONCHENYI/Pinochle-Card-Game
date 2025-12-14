package meld;

import java.util.*;
import ch.aplu.jcardgame.Card;
import pinochle.*;

public class CheckManager implements MeldCalculate {
    // Singleton instance of meld.CheckManager
    private static CheckManager instance = null;

    // List of all registered meld checking strategies
    private final List<Meld> melds = new ArrayList<>();

    // Private constructor ensures Singleton pattern
    private CheckManager(boolean extra) {
        // Register essential meld types
        registerMeld(new AceRunRoyalMarriageMeld());
        registerMeld(new AceRunExtraKingMeld());
        registerMeld(new AceRunExtraQueenMeld());
        registerMeld(new TenToAceRunMeld());

        // Register additional melds if 'extra' is enabled
        if (extra) {
            registerMeld(new DoubleRunMeld());
            registerMeld(new DixMeld());
            registerMeld(new RoyalMarriageMeld());
            registerMeld(new CommonMarriageMeld());
            registerMeld(new PinochleMeld());
            registerMeld(new DoublePinochleMeld());
            registerMeld(new AcesAroundMeld());
            registerMeld(new JacksAboundMeld());
        }
        // Sort melds by descending score for priority checking
        Collections.sort(melds, Comparator.comparingInt(Meld::getScore).reversed());
    }

    // Singleton access method
    public static CheckManager getInstance() {
        if (instance == null) instance = new CheckManager(true);
        return instance;
    }

    // Optional method to reset or configure a new instance
    public static void setInstance(boolean extra) {
        instance = new CheckManager(extra);
    }

    // Register a new meld checker
    public void registerMeld(Meld meld) {
        melds.add(meld);
    }

    // Clear all melds (typically for reconfiguration or testing)
    public void clearMelds() {
        melds.clear();
    }

    // Main method for evaluating meld score
    public MeldResult calculateScore(List<Card> hand, Suit trump) {
        int score = 0;
        List<Card> remaining = new ArrayList<>(hand);
        Map<String, List<Card>> matched = new LinkedHashMap<>();
        for (Meld meld : melds) {
            List<Card> meldCards = meld.check(remaining, trump);
            if (meldCards != null) {
                score += meld.getScore();
                matched.put(meld.getName(), meldCards);
                remaining.removeAll(meldCards);
            }
        }
        return new MeldResult(score, matched);
    }

    // Below are individual meld types, each implementing the meld.Meld interface

    public static class TenToAceRunMeld implements Meld {
        public String getName() { return "TenToAceRun"; }
        public int getScore() { return 150; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<Card> required = findCards(hand,
                    List.of(
                            new CardKey(Rank.TEN, trump),
                            new CardKey(Rank.JACK, trump),
                            new CardKey(Rank.QUEEN, trump),
                            new CardKey(Rank.KING, trump),
                            new CardKey(Rank.ACE, trump)
                    )
            );
            return required;
        }
    }

    public static class AceRunExtraKingMeld implements Meld {
        public String getName() { return "AceRunExtraKing"; }
        public int getScore() { return 190; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<CardKey> keys = List.of(
                    new CardKey(Rank.TEN, trump),
                    new CardKey(Rank.JACK, trump),
                    new CardKey(Rank.QUEEN, trump),
                    new CardKey(Rank.KING, trump),
                    new CardKey(Rank.KING, trump),
                    new CardKey(Rank.ACE, trump)
            );
            return findCards(hand, keys);
        }
    }

    public static class AceRunExtraQueenMeld implements Meld {
        public String getName() { return "AceRunExtraQueen"; }
        public int getScore() { return 190; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<CardKey> keys = List.of(
                    new CardKey(Rank.TEN, trump),
                    new CardKey(Rank.JACK, trump),
                    new CardKey(Rank.QUEEN, trump),
                    new CardKey(Rank.QUEEN, trump),
                    new CardKey(Rank.KING, trump),
                    new CardKey(Rank.ACE, trump)
            );
            return findCards(hand, keys);
        }
    }

    public static class RoyalMarriageMeld implements Meld {
        public String getName() { return "RoyalMarriage"; }
        public int getScore() { return 40; }
        public List<Card> check(List<Card> hand, Suit trump) {
            return findCards(hand, List.of(
                    new CardKey(Rank.KING, trump),
                    new CardKey(Rank.QUEEN, trump)
            ));
        }
    }

    public static class DixMeld implements Meld {
        public String getName() { return "Dix"; }
        public int getScore() { return 10; }
        public List<Card> check(List<Card> hand, Suit trump) {
            return findCards(hand, List.of(new CardKey(Rank.NINE, trump)));
        }
    }

    public static class AceRunRoyalMarriageMeld implements Meld {
        public String getName() { return "AceRunRoyalMarriage"; }
        public int getScore() { return 230; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<CardKey> keys = List.of(
                    new CardKey(Rank.TEN, trump),
                    new CardKey(Rank.JACK, trump),
                    new CardKey(Rank.QUEEN, trump),
                    new CardKey(Rank.QUEEN, trump),
                    new CardKey(Rank.KING, trump),
                    new CardKey(Rank.KING, trump),
                    new CardKey(Rank.ACE, trump)
            );
            return findCards(hand, keys);
        }
    }

    public static class DoubleRunMeld implements Meld {
        public String getName() { return "DoubleRun"; }
        public int getScore() { return 1500; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<CardKey> keys = Arrays.asList(
                    new CardKey(Rank.TEN, trump), new CardKey(Rank.TEN, trump),
                    new CardKey(Rank.JACK, trump), new CardKey(Rank.JACK, trump),
                    new CardKey(Rank.QUEEN, trump), new CardKey(Rank.QUEEN, trump),
                    new CardKey(Rank.KING, trump), new CardKey(Rank.KING, trump),
                    new CardKey(Rank.ACE, trump), new CardKey(Rank.ACE, trump)
            );
            return findCards(hand, keys);
        }
    }

    public static class CommonMarriageMeld implements Meld {
        public String getName() { return "CommonMarriage"; }
        public int getScore() { return 20; }
        public List<Card> check(List<Card> hand, Suit trump) {
            for (Suit s : Suit.values()) {
                if (s == trump) continue;
                List<Card> result = findCards(hand, List.of(
                        new CardKey(Rank.KING, s), new CardKey(Rank.QUEEN, s)
                ));
                if (result != null) return result;
            }
            return null;
        }
    }

    public static class PinochleMeld implements Meld {
        public String getName() { return "pinochle.Pinochle"; }
        public int getScore() { return 40; }
        public List<Card> check(List<Card> hand, Suit trump) {
            return findCards(hand, List.of(
                    new CardKey(Rank.JACK, Suit.DIAMONDS),
                    new CardKey(Rank.QUEEN, Suit.SPADES)
            ));
        }
    }

    public static class DoublePinochleMeld implements Meld {
        public String getName() { return "DoublePinochle"; }
        public int getScore() { return 300; }
        public List<Card> check(List<Card> hand, Suit trump) {
            return findCards(hand, List.of(
                    new CardKey(Rank.JACK, Suit.DIAMONDS), new CardKey(Rank.JACK, Suit.DIAMONDS),
                    new CardKey(Rank.QUEEN, Suit.SPADES), new CardKey(Rank.QUEEN, Suit.SPADES)
            ));
        }
    }

    public static class AcesAroundMeld implements Meld {
        public String getName() { return "AcesAround"; }
        public int getScore() { return 100; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<CardKey> keys = new ArrayList<>();
            for (Suit s : List.of(Suit.SPADES, Suit.HEARTS, Suit.DIAMONDS, Suit.CLUBS)) {
                keys.add(new CardKey(Rank.ACE, s));
            }
            return findCards(hand, keys);
        }
    }

    public static class JacksAboundMeld implements Meld {
        public String getName() { return "JacksAbound"; }
        public int getScore() { return 400; }
        public List<Card> check(List<Card> hand, Suit trump) {
            List<CardKey> keys = new ArrayList<>();
            for (Suit s : List.of(Suit.SPADES, Suit.HEARTS, Suit.DIAMONDS, Suit.CLUBS)) {
                keys.add(new CardKey(Rank.JACK, s));
                keys.add(new CardKey(Rank.JACK, s));
            }
            return findCards(hand, keys);
        }
    }

    // Helper class used for matching cards based on rank and suit
    static class CardKey {
        final Rank rank;
        final Suit suit;
        CardKey(Rank rank, Suit suit) {
            this.rank = rank;
            this.suit = suit;
        }
        boolean matches(Card card) {
            return card.getRank() == rank && suit.equalValue((Suit)card.getSuit());
        }
        @Override
        public boolean equals(Object o) {
            if (!(o instanceof CardKey)) return false;
            CardKey other = (CardKey)o;
            return rank == other.rank && suit.equalValue(other.suit);
        }
        @Override
        public int hashCode() { return rank.hashCode() * 31 + suit.hashCode(); }
    }

    // Utility method for locating and removing specific cards from a hand
    static List<Card> findCards(List<Card> hand, List<CardKey> keys) {
        List<Card> result = new ArrayList<>();
        List<Card> tempHand = new ArrayList<>(hand);
        for (CardKey key : keys) {
            boolean found = false;
            for (Card card : tempHand) {
                if (key.matches(card)) {
                    result.add(card);
                    tempHand.remove(card);
                    found = true;
                    break;
                }
            }
            if (!found) return null;
        }
        return result;
    }
}