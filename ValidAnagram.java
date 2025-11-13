import java.util.HashMap;

public class ValidAnagram {

    public static boolean isAnagram ( String source, String target){
        if ( source == null || target == null  || source.length() == 0 || target.length() == 0  ){
            return false;
        }  
        if( source.length() !=  target.length()){
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();
        for ( char i : source.toCharArray()){
            map.put ( i, map.getOrDefault( i, 0) +1);
        }

        for ( char i : target.toCharArray()){
            if ( !map.containsKey(i)){
                return false;
            }
            map.put ( i, map.get(i) - 1);
        }


        for (char i : map.keySet()){
            if ( map.get(i) != 0){
                return false;
            }
        }
        return true;
    }

    public static boolean isAnagram2 ( String source, String target){
        if ( source == null || target == null  || source.length() == 0 || target.length() == 0  ){
            return false;
        }  
        if( source.length() !=  target.length()){
            return false;
        }

        int [] counts = new int [26];

        for ( int i =0; i < source.length(); i++){
            counts[source.charAt(i)- 'a']++;
            counts[target.charAt(i)- 'a']--;

        }
        

        for (int i : counts){
            if ( i != 0){
                return false;
            }
        }
        return true;
    }


       public static void main ( String[] args){
        String [] source1   = {"Hello", "aaaaa", "banana", "", "abcdEfgh" };
        String [] target1   = {"loHle", "aaAaa", "nnbsb", "", "Efghabcd" };
        
        String [] source2   = {"hello", "aaaaa", "banana", "", "abcdefgh" };
        String [] target2   = {"lohle", "aaaaa", "nnbsb", "", "efghabcd" };

        System.out.println(" ####### Algorithm #1 - works for all characters" );
        for ( int i = 0; i < source1.length; i++){
            System.out.print((i+1) + ".\tSource String: ");
            System.out.print(source1[i] + "   ");
            System.out.print( "Target String: ");
            System.out.println(target1[i] + "   ");            
            System.out.println(" \tIs Anagram:  " + isAnagram(source1[i], target1[i]) );
            System.out.println(new String (new char[100]).replace('\0', '-') );

        }

        System.out.println(" ####### Algorithm #2 - works only for smaller 26 characters" );
        for ( int i = 0; i < source2.length; i++){
            System.out.print((i+1) + ".\tSource String: ");
            System.out.print(source2[i] + "   ");
            System.out.print( "Target String: ");
            System.out.println(target2[i] + "   ");            
            System.out.println(" \tIs Anagram:  " + isAnagram2(source2[i], target2[i]) );
            System.out.println(new String (new char[100]).replace('\0', '-') );

        }

    }
    
}
