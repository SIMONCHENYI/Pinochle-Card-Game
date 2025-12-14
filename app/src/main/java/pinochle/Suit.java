package pinochle;

public enum Suit {
    SPADES("S"), HEARTS("H"),
    DIAMONDS("D"), CLUBS("C"),
    SPADESTWO("S"), HEARTSTWO("H"),
    DIAMONDSTWO("D"), CLUBSTWO("C");
    private String suitShortHand = "";

    Suit(String shortHand) {
        this.suitShortHand = shortHand;
    }

    public static Suit of(String trumpSuit) {
        for (Suit suit : Suit.values()) {
            if (suit.getSuitShortHand().equals(trumpSuit)) {
                return suit;
            }
        }
        return null;
    }

    public boolean equalValue(Suit suit) {
        return this.getSuitShortHand().equals(suit.getSuitShortHand());
    }

    public String getSuitShortHand() {
        return suitShortHand;
    }
}
