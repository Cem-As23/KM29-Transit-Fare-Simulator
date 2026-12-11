public class TransitCard {
    private final String cardId;
    private double balance;
    private int boardingStopIndex;
    private boolean inTransit;

    public TransitCard(String cardId, double initialBalance) {
        this.cardId = cardId;
        this.balance = initialBalance;
        this.boardingStopIndex = -1;
        this.inTransit = false;
    }

    public String getCardId() {
        return cardId;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isInTransit() {
        return inTransit;
    }

    public int getBoardingStopIndex() {
        return boardingStopIndex;
    }

    public void deduct(double amount) {
        if (balance < amount) {
            throw new IllegalStateException("Insufficient balance on card " + cardId);
        }
        balance -= amount;
    }

    public void refund(double amount) {
        balance += amount;
    }

    public void startTrip(int stopIndex) {
        this.boardingStopIndex = stopIndex;
        this.inTransit = true;
    }

    public void endTrip() {
        this.boardingStopIndex = -1;
        this.inTransit = false;
    }
}