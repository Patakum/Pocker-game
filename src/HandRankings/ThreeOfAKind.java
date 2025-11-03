package HandRankings;

public class ThreeOfAKind {
    public static boolean isThreeOfAKind(int[] manyOfValues) {
        for (int value : manyOfValues) {
            if (value == 3) {
                return true;
            }
        }
        return false;
    }

    public static int getThreeOfAKindValue(int[] manyOfValues) {
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 3) {
                return i;
            }
        }
        return -1;
    }
}
