import java.util.Arrays;
import java.util.List;

public class KM29Route {
    private static final List<String> STOPS = Arrays.asList(
        "Marmara Eğitim Köyü", "Fındıklı Mahallesi", "Maltepe Üniversitesi", "Zümrütevler",
        "Başıbüyük", "Süreyyapaşa Hastanesi", "Narcity", "Nish Adalar",
        "Kiptaş Adatepe", "Adatepe", "Aydınevler", "Küçükyalı Metro",
        "Karayolları", "Altıntepe", "Bostancı Köprüsü", "Kozyatağı Metro",
        "İçerenköy", "Kayışdağı", "Yeditepe Üniversitesi", "İnönü Mahallesi",
        "Ataşehir", "Ferhatpaşa", "Samandıra", "Sancaktepe",
        "Sarıgazi", "Yenidoğan", "Taşdelen", "Çekmeköy",
        "Madenler", "Dudullu", "İmes", "Modoko",
        "Kartal Köprüsü", "Soğanlık", "Atalar", "Cevizli Peronlar"
    );

    private final int[] boardingCounts;
    private final int[] alightingCounts;

    public KM29Route() {
        this.boardingCounts = new int[STOPS.size()];
        this.alightingCounts = new int[STOPS.size()];
    }

    public int getTotalStops() {
        return STOPS.size();
    }

    public String getStopName(int index) {
        if (index < 0 || index >= STOPS.size()) {
            throw new IllegalArgumentException("Invalid stop index: " + index);
        }
        return STOPS.get(index);
    }

    public void recordBoarding(int stopIndex) {
        if (stopIndex >= 0 && stopIndex < boardingCounts.length) {
            boardingCounts[stopIndex]++;
        }
    }

    public void recordAlighting(int stopIndex) {
        if (stopIndex >= 0 && stopIndex < alightingCounts.length) {
            alightingCounts[stopIndex]++;
        }
    }

    public void printDensityMap() {
        System.out.println("\n================ KM29 STOP DENSITY HEATMAP ================");
        System.out.printf("%-4s | %-24s | %-12s | %-12s%n", "ID", "Stop Name", "Boardings", "Alightings");
        System.out.println("-----------------------------------------------------------");

        for (int i = 0; i < STOPS.size(); i++) {
            String boardBar = "█".repeat(boardingCounts[i]);
            String alightBar = "▓".repeat(alightingCounts[i]);
            System.out.printf("%02d   | %-24s | %-3d %-8s | %-3d %-8s%n",
                i + 1,
                STOPS.get(i),
                boardingCounts[i], boardBar,
                alightingCounts[i], alightBar
            );
        }
        System.out.println("===========================================================\n");
    }
}