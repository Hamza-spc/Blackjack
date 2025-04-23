
package game;

import cards.Card;

public class Dealer extends Participant {

    public Dealer() {
        super("Dealer");
    }

    @Override
    public void hit() {
        System.out.println("Le Dealer tire une carte.");
    }

    @Override
    public void stand() {
        System.out.println("Le Dealer reste.");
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

    public void showFirstCard() {
        if (!hand.isEmpty()) {
            System.out.println("Carte du dealer : " + hand.get(0));
        }
    }

}
