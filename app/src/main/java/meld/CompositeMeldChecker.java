package meld;

import java.util.ArrayList;
import java.util.List;
import ch.aplu.jcardgame.Card;
import pinochle.*;

// meld.CompositeMeldChecker:
// Implements Composite Pattern to allow combining multiple Melds into a single check.
// Not used in current game rules, but designed for potential future extensions.
public class CompositeMeldChecker implements Meld {
    // List of component melds that form this composite meld
    private final List<Meld> components = new ArrayList<>();
    // Name of the composite meld
    private final String name;
    // Total score awarded if all components are matched
    private final int score;

    public CompositeMeldChecker(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Adds a child meld to the composite.
    public void add(Meld meld) {
        components.add(meld);
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Checks if all component melds can be matched using the given hand.
    public List<Card> check(List<Card> hand, Suit trump) {
        List<Card> used = new ArrayList<>();
        List<Card> tempHand = new ArrayList<>(hand);

        for (Meld m : components) {
            List<Card> match = m.check(tempHand, trump);
            if (match == null) return null; // fail one = fail all
            used.addAll(match);
            tempHand.removeAll(match);
        }
        return used;
    }
}
