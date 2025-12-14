package meld;

import ch.aplu.jcardgame.Card;
import java.util.List;
import pinochle.*;

public interface MeldCalculate {
    MeldResult calculateScore(List<Card> hand, Suit trump);
}
