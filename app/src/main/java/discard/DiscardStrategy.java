package discard;

import ch.aplu.jcardgame.Card;

import java.util.List;

public interface DiscardStrategy {
    List<Card> discard(List<Card> handCards, String trumpSuit);
}
