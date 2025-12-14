package pinochle;

import ch.aplu.jcardgame.Card;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// This class represents the result of checking melds in a player's hand.
// It stores the total score and a mapping from meld names to the cards that satisfied each meld.
public class MeldResult {
    private final int score;
    private final Map<String, List<Card>> matchedMelds;

    // Constructor to initialise the score and matched melds
    public MeldResult(int score, Map<String, List<Card>> matchedMelds) {
        this.score = score;
        this.matchedMelds = matchedMelds;
    }

    // Returns the total score
    public int getScore() {
        return score;
    }

    // Returns a list of all matched meld names
    public List<String> getMelds() {
        return new ArrayList<>(matchedMelds.keySet());
    }

    // Prints the score and each matched meld with its corresponding cards
    public void print() {
        System.out.println("Score: " + score);
        for (Map.Entry<String, List<Card>> entry : matchedMelds.entrySet()) {
            System.out.print(entry.getKey() + ": ");
            for (Card card : entry.getValue()) {
                System.out.print(card + " ");
            }
            System.out.println();
        }
    }
}
