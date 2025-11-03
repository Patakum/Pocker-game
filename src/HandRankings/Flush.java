package HandRankings;

public class Flush {
    public static boolean isFlush(int[] manyOfSuites) {
        for (int suit : manyOfSuites) {
            if (suit == 5) {
                return true;
            }
        }
        return false;
    }
}
