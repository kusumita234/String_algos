import java.util.HashMap;
public class FindTheDifference {
    public static char difference ( String source, String target) {
        if ( source == null || target == null || target.length() == 0){
            return '\0';
        }

        HashMap <Character, Integer> map = new HashMap<>();
        for ( char c : source.toCharArray()){
            map.put ( c, map.getOrDefault(c, 0) +1);
        }

        for ( char c : target.toCharArray()){
            if ( !map.containsKey(c) || map.get(c) ==0) {
                //System.out.println("c = " + c + " map.containsKey(c) = " + map.containsKey(c) + " map.get(c) = " + map.get(c));
                return c;
            }
            //System.out.println("c = " + c + " map.get(c) = " + map.get(c));
            map.put ( c, map.getOrDefault(c, 0) - 1);

        }

        return '\0';

    }

    public static void main ( String[] args){
        String []source  = {"helo", "happ", "dess", "", "aaa" };
        String []target  = {"hello", "happy", "dress", "t", "yaaa" };

        for ( int i = 0; i < source.length; i++){
            System.out.print((i+1) + ".\tSource String: ");
            System.out.print(source[i] + " , ");
            System.out.print("Target String: ");
            System.out.print(target[i] + " , ");
            System.out.print("Difference in character : " );
            char output = difference( source[i], target[i]);
            System.out.println( output == '\0' ? "No Difference" : output);
            System.out.println(new String (new char[100]).replace('\0', '-') );


        }

    }
}
