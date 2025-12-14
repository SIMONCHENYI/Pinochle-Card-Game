package meld;

import ch.aplu.jcardgame.Card;

import java.util.List;
import pinochle.*;

public interface Meld {
    String getName();
    int getScore();
    List<Card> check(List<Card> hand, Suit trump);
}