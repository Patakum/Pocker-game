package HandRankings;

public class RoyalFlush {

    public static boolean isRoyalFlush(int[] manyOfSuites, int[] manyOfValues) {
        for(int i=0; i<manyOfSuites.length; i++){
            if(manyOfSuites[i]>=5){
                if(manyOfValues[8]==1
                        && manyOfValues[9]==1
                        && manyOfValues[10]==1
                        && manyOfValues[11]==1
                        && manyOfValues[12]==1){
                    return true;
                }
            }
        }
        return false;
    }
}
