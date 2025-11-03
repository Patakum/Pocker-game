package HandRankings;

public class StraightFlush {
    public static boolean isStraightFlush(int[] manyOfSuites, int[] manyOfValues) {
        for (int i = 0; i < manyOfSuites.length; i++) {
            if (manyOfSuites[i] >= 5) {
                for (int j = 0; j <= 8; j++) {
                    if (manyOfValues[j] >= 1 && manyOfValues[j + 1] >= 1 && manyOfValues[j + 2] >= 1 && manyOfValues[j + 3] >= 1 && manyOfValues[j + 4] >= 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
