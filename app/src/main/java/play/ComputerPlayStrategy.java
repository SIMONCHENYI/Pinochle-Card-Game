package play;

import ch.aplu.jcardgame.Card;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import pinochle.*;

public class ComputerPlayStrategy implements PlayStrategy {
    @Override
    public Card playCard(Pinochle.PlayStrategyEnv env) {
        // If no cards have been played yet this round, choose a lead card
        if (env.playField().isEmpty()) {
            return leadCard(env);
        } else {
            return followCard(env);
        }
    }

    // Strategy for choosing a card when leading the trick
    public Card leadCard(Pinochle.PlayStrategyEnv env) {
        int bestScore = Integer.MIN_VALUE;
        Card bestCard = env.validCards().get(0);

        System.out.println("---");
        for (Card myCard : env.validCards()) {
            int minScore = Integer.MAX_VALUE;

            // Simulate removing the card from hand
            List<Card> myHandAfter = new ArrayList<>(env.self());
            myHandAfter.remove(myCard);
            // Simulate playing the card
            List<Card> playField = new ArrayList<>();
            playField.add(myCard);
            // Get all valid cards the opponent can play in response
            List<Card> oppValid = env.getValidCards().get(env.opponent(), playField);

            for (Card oppCard : oppValid) {
                List<Card> oppHandAfter = new ArrayList<>(env.opponent());
                oppHandAfter.remove(oppCard);

                // Simulate the full round
                List<Card> round = new ArrayList<>();
                round.add(myCard);
                round.add(oppCard);

                // Evaluate the trick outcome
                boolean iWin = env.checkWinner(myCard, oppCard);
                int trickScore = env.getTrickScore(myCard, oppCard);

                // If win, score is positive; otherwise, it's negative
                int score = iWin ? trickScore : -trickScore;

                System.out.println(myCard + " - " + oppCard + "-"+ score);
                if (score < minScore) minScore = score;
            }

            // Pick the card that maximises our worst-case outcome (minimax)
            if (minScore > bestScore || (minScore == bestScore &&
                isHigher(bestCard, myCard, env.trumpSuit()))) {
                bestScore = minScore;
                bestCard = myCard;
            }
        }
        return bestCard;
    }

    // Strategy for responding to opponent's lead
    private Card followCard(Pinochle.PlayStrategyEnv env) {
        return env.validCards().stream()
                .min(Comparator.comparingInt(c -> ((Rank)c.getRank()).getRankCardValue()))
                .orElse(env.validCards().get(0));
    }

    // Helper method to compare card rank values
    private boolean isHigher(Card bestCard, Card myCard, String trumpSuit) {
        return ((Rank)bestCard.getRank()).getRankCardValue() > ((Rank)myCard.getRank()).getRankCardValue();
    }
}

