package HandRankings;

public class HighCard {
    public static int getHighCard(int[] manyOfValues) {
        for (int i = manyOfValues.length - 1; i >= 0; i--) {
            if (manyOfValues[i] > 0) {
                return i;
            }
        }
        return -1;
    }
}
