package HandRankings;

public class Straight {
    public static boolean isStraight(int[] manyOfValues) {
        for (int i = 0; i <= 8; i++) {
            if (manyOfValues[i] >= 1 && manyOfValues[i + 1] >= 1 && manyOfValues[i + 2] >= 1 && manyOfValues[i + 3] >= 1 && manyOfValues[i + 4] >= 1) {
                return true;
            }
        }
        return false;
    }


}
