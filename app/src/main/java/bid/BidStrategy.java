package bid;

import ch.aplu.jcardgame.Card;

import java.util.*;
import pinochle.Suit;
public interface BidStrategy {
    int nextBid(int lastBid, List<Card> hand, Suit trumpSuit);
}

