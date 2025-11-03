package HandRankings;

public class TwoPair {
    public static boolean isTwoPair(int[] manyOfValues) {
        int pairCount = 0;
        for (int value : manyOfValues) {
            if (value == 2) {
                pairCount++;
            }
        }
        return pairCount == 2;
    }

    public static int getHighestPairValue(int[] manyOfValues) {
        int highestPairValue = -1;
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 2) {
                highestPairValue = i;
            }
        }
        return highestPairValue;
    }

    public static int getLowestPairValue(int[] manyOfValues) {
        int lowestPairValue = -1;
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 2) {
                lowestPairValue = i;
                break;
            }
        }
        return lowestPairValue;
    }
}
