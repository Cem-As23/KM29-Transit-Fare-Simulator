public class FareCalculator {
    public static final double BASE_FARE = 55.00;
    public static final double MISSED_TAP_OUT_PENALTY = 20.00;

    private final KM29Route route;

    public FareCalculator(KM29Route route) {
        this.route = route;
    }

    public void tapIn(TransitCard card, int stopIndex) {
        if (card.isInTransit()) {
            System.out.printf("[WARNING] Card %s did not tap out on previous trip! Applying %.2f TRY penalty.%n",
                card.getCardId(), MISSED_TAP_OUT_PENALTY);
            card.deduct(MISSED_TAP_OUT_PENALTY);
            card.endTrip();
        }

        card.deduct(BASE_FARE);
        card.startTrip(stopIndex);
        route.recordBoarding(stopIndex);

        System.out.printf("[TAP-IN]  Card %s boarded at Stop %02d (%s) | Deducted: %.2f TRY | Balance: %.2f TRY%n",
            card.getCardId(), stopIndex + 1, route.getStopName(stopIndex), BASE_FARE, card.getBalance());
    }

    public void tapOut(TransitCard card, int stopIndex) {
        if (!card.isInTransit()) {
            System.out.printf("[ERROR]   Card %s has no active trip to tap out.%n", card.getCardId());
            return;
        }

        int stopsTraveled = Math.abs(stopIndex - card.getBoardingStopIndex());
        double refundRate = calculateRefundRate(stopsTraveled);
        double refundAmount = BASE_FARE * refundRate;
        double netFare = BASE_FARE - refundAmount;

        card.refund(refundAmount);
        card.endTrip();
        route.recordAlighting(stopIndex);

        System.out.printf("[TAP-OUT] Card %s alighted at Stop %02d (%s) | Stops: %d | Refund: %.2f TRY | Net Fare: %.2f TRY | Balance: %.2f TRY%n",
            card.getCardId(), stopIndex + 1, route.getStopName(stopIndex), stopsTraveled, refundAmount, netFare, card.getBalance());
    }

    private double calculateRefundRate(int stopsTraveled) {
        if (stopsTraveled <= 14) {
            return 0.50;
        } else if (stopsTraveled <= 29) {
            return 0.25;
        } else {
            return 0.00;
        }
    }
}