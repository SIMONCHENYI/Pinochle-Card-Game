package play;

import ch.aplu.jcardgame.Card;
import pinochle.*;

public interface PlayStrategy {
    Card playCard(Pinochle.PlayStrategyEnv playStrategyEnv);
}
