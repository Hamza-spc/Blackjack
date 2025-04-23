
package game;

import java.util.ArrayList;
import cards.Card;

public abstract class Participant implements GameAction {
    protected String name;
    protected ArrayList<Card> hand = new ArrayList<>();

    public Participant(String name) {
        this.name = name;
    }

    public void receiveCard(Card card) {
        hand.add(card);
    }

    public void showHand() {
        for (Card card : hand) {
            System.out.println(card);
        }
    }

    public abstract int calculateScore();
}
