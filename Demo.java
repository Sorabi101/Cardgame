package day9;

import java.util.List;

public class Demo {
    public static void main(String[] args) {
        Deck deck = new Deck();
        TwoPlayerDeal deal = new TwoPlayerDeal(deck);

        List<String> A = deal.getPlayerA();
        List<String> B = deal.getPlayerB();

        System.out.println("Player A (26): " + A);
        System.out.println("Player B (26): " + B);

        String aTop = A.get(0);
        String bTop = B.get(0);
        int cmp = CardUtil.compareByNumber(aTop, bTop);

        System.out.println("\nTop draw:");
        System.out.println("A -> " + aTop);
        System.out.println("B -> " + bTop);
        System.out.println(cmp > 0 ? "A wins" : cmp < 0 ? "B wins" : "Tie");
    }
}