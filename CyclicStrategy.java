package ch10.Sample;

public class CyclicStrategy implements Strategy {
    private int index = 0;

    @Override
    public Hand nextHand() {
        Hand hand = Hand.getHand(index % 3);
        index++;
        return hand;
    }

    @Override
    public void study(boolean win) {
        
    }
}