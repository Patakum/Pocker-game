package HandRankings;

public class OnePair {
    public static boolean isOnePair( int[] manyOfValues) {
        for (int value : manyOfValues) {
            if (value == 2) {
                return true;
            }
        }
        return false;
    }

    public static int getPairValue(int[] manyOfValues) {
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 2) {
                return i;
            }
        }
        return -1;
    }
}
