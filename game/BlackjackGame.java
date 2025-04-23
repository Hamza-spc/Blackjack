
package game;

import cards.*;
import java.util.Scanner;

public class BlackjackGame {
    private Deck deck = new Deck();
    private Player player = new Player("Joueur");
    private Dealer dealer = new Dealer();

    public void startGame() {
        deck.shuffle();

        // distribution
        player.receiveCard(deck.drawCard());
        dealer.receiveCard(deck.drawCard()); // Carte visible
        player.receiveCard(deck.drawCard());
        dealer.receiveCard(deck.drawCard()); // Carte cachée


        System.out.println("\nMain du joueur:");
        player.showHand();
        System.out.println("Score : " + player.calculateScore());

        System.out.println("\nCarte du dealer (invisible)");
        dealer.showFirstCard();

        // Joueur
        Scanner scanner = new Scanner(System.in);
        String choice;

        while (true) {
            System.out.print("\nTirer une carte (hit) ou rester (stand) ? ");
            choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("hit")) {
                player.hit();
                player.receiveCard(deck.drawCard());
                System.out.println("\nMain du joueur:");
                player.showHand();
                System.out.println("Score : " + player.calculateScore());

                if (player.calculateScore() > 21) {
                    System.out.println("Vous avez perdu !");
                    return;
                }
            } else {
                player.stand();
                break;
            }
        }

        System.out.println("\nMain complète du dealer:");
        dealer.showHand();

        //  Dealer
        while (dealer.calculateScore() < 17) {
            dealer.hit();
            dealer.receiveCard(deck.drawCard());
        }

        // resultat
        int playerScore = player.calculateScore();
        int dealerScore = dealer.calculateScore();

        System.out.println("\nScore Joueur : " + playerScore);
        System.out.println("Score Dealer : " + dealerScore);

        if (dealerScore > 21 || playerScore > dealerScore) {
            System.out.println("Vous gagnez !");
        } else if (playerScore == dealerScore) {
            System.out.println("Égalité !");
        } else {
            System.out.println("Le Dealer gagne !");
        }
    }

}
