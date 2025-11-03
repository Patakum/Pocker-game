package HandRankings;

public class TypeOfCards {
    private static Character[] suits = {'H', 'D', 'C', 'S'};
    private static Character[] value = {'2', '3', '4', '5', '6', '7', '8', '9', 'T', 'J', 'Q', 'K', 'A'};

    public static Character[] getSuits(){
        return suits;
    }

    public static Character[] getValue(){
        return value;
    }

    public static int[] howManySameSuites(String cards){
        int[] counter= new int[4];
        for(int i=1; i<cards.length(); i+=3){
            for(int j=0; j<suits.length; j++){
                if(cards.charAt(i)==suits[j]){
                    counter[j]++;
                }
            }
        }
        return counter;
    }

    public static int[] howManySameValues(String cards){
        int[] counter= new int[13];
        for(int i=0; i<cards.length(); i+=3){
            for(int j=0; j<value.length; j++){
                if(cards.charAt(i)==value[j]){
                    counter[j]++;
                }
            }
        }
        return counter;
    }


}
