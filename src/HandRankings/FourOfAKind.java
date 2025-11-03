package HandRankings;

public class FourOfAKind {
    public static boolean isFourOfAKind(int[] manyOfValues) {
        for (int value : manyOfValues) {
            if (value == 4) {
                return true;
            }
        }
        return false;
    }

    public static int getFourOfAKindValue(int[] manyOfValues) {
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 4) {
                return i;
            }
        }
        return -1;
    }

    public static int getFourOfAKindKicker(int[] manyOfValues) {
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 1) {
                return i;
            }
        }
        return -1;
    }

}
