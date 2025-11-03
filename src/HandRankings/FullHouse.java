package HandRankings;

public class FullHouse {
    public static boolean isFullHouse(int[] manyOfValues) {
        boolean threeOfAKind = false;
        boolean pair = false;
        for (int value : manyOfValues) {
            if (value == 3) {
                threeOfAKind = true;
            } else if (value == 2) {
                pair = true;
            }
            if (threeOfAKind && pair){
                break;
            }
        }
        return threeOfAKind && pair;
    }

    public static int getThreeOfAKindValue(int[] manyOfValues) {
        for (int i = 0; i < manyOfValues.length; i++) {
            if (manyOfValues[i] == 3) {
                return i;
            }
        }
        return -1;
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
