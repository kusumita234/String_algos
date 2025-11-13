public class ReverseString {

    public static String reverse ( String s){
        if ( s == null || s.length()== 0){
            return "";
        }

        char [] characters = s.toCharArray();
        int start = 0;
        int end = s.length() - 1;

        while ( start < end){
            char temp = characters[end];
            characters[end] = characters[start];
            characters[start] = temp;
            start++;
            end--;
        }

        return new String (characters);

    }

    public static void main ( String[] args){
        String []input  = {"hello", "aaaaa", "ababa", "", "AKSDKsscsdsASCDCsss" };

        for ( int i = 0; i < input.length; i++){
            System.out.print((i+1) + ".\tInput String: ");
            System.out.println(input[i]);
            System.out.print(" \tReversed String: ");
            System.out.println(reverse(input[i]));

        }

    }
    
}
