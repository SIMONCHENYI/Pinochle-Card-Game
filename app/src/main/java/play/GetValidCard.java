package play;

import ch.aplu.jcardgame.Card;

import java.util.List;

public interface GetValidCard {
    List<Card> get(List<Card> playerCards, List<Card> existingCards);
}
