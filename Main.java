package ch10.Sample;

public class Main {
    public static void main(String[] args) {

        Player player1 = new Player("Taro", new RandomStrategy(0));
        Player player2 = new Player("Bob", new CyclicStrategy());

        System.out.println("===== CyclicStrategy 테스트 =====");
        Strategy cyclic = new CyclicStrategy();

        for (int i = 0; i < 9; i++) {
            Hand hand = cyclic.nextHand();
            System.out.println((i + 1) + "번째: " + hand);
            cyclic.study(false);
        }

        System.out.println("\n===== 게임 결과 =====");
        for (int i = 0; i < 10; i++) {
            Hand h1 = player1.nextHand();
            Hand h2 = player2.nextHand();

            if (h1.isStrongerThan(h2)) {
                System.out.println((i + 1) + "번째: 승");
                player1.win();
                player2.lose();
            } else if (h2.isStrongerThan(h1)) {
                System.out.println((i + 1) + "번째: 패");
                player1.lose();
                player2.win();
            } else {
                System.out.println((i + 1) + "번째: 무");
                player1.even();
                player2.even();
            }
        }

        System.out.println("\n===== 최종 결과 =====");
        System.out.println("Taro: " + player1);
        System.out.println("Bob: " + player2);
    }
}