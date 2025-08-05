package day9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WarGameTest {

	public static void main(String[] args) {
        // Small fixed deck with 6 cards (easy to follow)
        // Format: "♠ ACE", "♥ 2", etc.
        List<String> testDeck = Arrays.asList(
            "♠ ACE", "♥ J", "♦ ACE", "♣ Q", "♠ 10", "♠ 8"
        );

        // Deal manually: first 3 cards to Player A, last 3 to Player B
        List<String> playerA = new ArrayList<>(testDeck.subList(0, 3));
        List<String> playerB = new ArrayList<>(testDeck.subList(3, 6));

        WarGame game = new WarGame(playerA, playerB);

        System.out.println("Initial situation (top card first):\n" + game);
        int round = 0;
        while (round < 100 && game.getWinner() < 0) {
            round++;
            game.playRound();
            if (game.getWinner() < 0) { 
                System.out.println("State after round " + round + ":\n" + game);
            }
        }
        System.out.println("Winner: " + game.getWinner());
    }

}
