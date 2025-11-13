import java.util.HashMap;

public class FirstUniqueCharacterInString {
    public static char firstUniqueChar ( String s){
        if ( s== null || s.length() ==0){
            return '\0';
        }
        
        HashMap<Character, Integer> map = new HashMap<>();
        for ( int i =0; i <s.length(); i++){
            if(!map.containsKey(s.charAt(i))){
                map.put(s.charAt(i), i );
            } else {
                map.put(s.charAt(i), -1 );
            }
        }

        int minIndex = Integer.MAX_VALUE;

        for ( char c : map.keySet()){
            if (map.get(c) > -1 &&  map.get(c) < minIndex) {
                minIndex = map.get(c);
            }
        }
        if(minIndex == Integer.MAX_VALUE){
            return '\0';
        }

        return s.charAt(minIndex);

    }

    public static void main ( String[] args){
        String []input  = {"hello", "aaaaa", "abcdefgh", "", "andnakdnkf" };

        for ( int i = 0; i < input.length; i++){
            System.out.print((i+1) + ".\tInput String: ");
            System.out.print(input[i] + " , ");
            System.out.print(" \tFirt unique character : ");
            char output = firstUniqueChar(input[i]);
            System.out.println( output == '\0' ? "No Unique Character" : output);

        }

    }
    
}
