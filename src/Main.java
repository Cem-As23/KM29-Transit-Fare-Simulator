import java.util.Random;

public class Main {
    public static void main(String[] args) {
        KM29Route km29 = new KM29Route();
        FareCalculator calculator = new FareCalculator(km29);

        System.out.println("=== KM29 DISTANCE-BASED TRANSIT FARE SIMULATION ===\n");

        TransitCard card1 = new TransitCard("IST-1001", 200.00);
        calculator.tapIn(card1, 0);
        calculator.tapOut(card1, 11);

        System.out.println();

        TransitCard card2 = new TransitCard("IST-1002", 150.00);
        calculator.tapIn(card2, 2);
        calculator.tapOut(card2, 20);

        System.out.println();

        TransitCard card3 = new TransitCard("IST-1003", 100.00);
        calculator.tapIn(card3, 0);
        calculator.tapOut(card3, 35);

        System.out.println();

        TransitCard card4 = new TransitCard("IST-1004", 250.00);
        calculator.tapIn(card4, 14);
        calculator.tapIn(card4, 32);
        calculator.tapOut(card4, 35);

        simulateRushHourTraffic(calculator, km29.getTotalStops(), 45);

        km29.printDensityMap();
    }

    private static void simulateRushHourTraffic(FareCalculator calculator, int totalStops, int passengerCount) {
        Random random = new Random(42);
        System.out.println("\n--- Simulating " + passengerCount + " Rush-Hour Commuters ---");

        for (int i = 0; i < passengerCount; i++) {
            TransitCard commuter = new TransitCard("COMM-" + (2000 + i), 300.00);
            int board = random.nextInt(totalStops - 1);
            int alight = board + 1 + random.nextInt(totalStops - 1 - board);

            calculator.tapIn(commuter, board);
            if (random.nextDouble() > 0.10) {
                calculator.tapOut(commuter, alight);
            }
        }
    }
}