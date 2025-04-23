
package game;

import cards.Card;

public class Player extends Participant {

    public Player(String name) {
        super(name);
    }

    @Override
    public void hit() {
        System.out.println(name + " tire une carte.");
    }

    @Override
    public void stand() {
        System.out.println(name + " reste.");
    }

    @Override
    public int calculateScore() {
        int score = 0;
        int aceCount = 0;

        for (Card card : hand) {
            score += card.getValue();
            if (card.getRank().equals("AS")) aceCount++;
        }

        while (score > 21 && aceCount > 0) {
            score -= 10;
            aceCount--;
        }

        return score;
    }
}
