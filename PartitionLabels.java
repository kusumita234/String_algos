import java.util.List;
import java.util.ArrayList;

public class PartitionLabels {
    public static List<Integer> findPartitions( String s) {
        if (s == null || s.length() == 0) {
            return null;
        }
        List<Integer> partitions =  new ArrayList<Integer>();
        int[] lastSeenIndex = new int [26];
        for ( int i = 0; i < s.length(); i++){
            lastSeenIndex[s.charAt(i) - 'a'] = i;
        }
        int i = 0;
        while ( i < s.length()){
            int j = i;
            int end = lastSeenIndex[s.charAt(i) - 'a'];
            while ( j != end){
                end = Math.max(end, lastSeenIndex[s.charAt(j++) - 'a'] );
            }

            partitions.add(j -i +1);
            i = j +1;

        }

    return partitions;

    }

    public static void main ( String[] args){
        String []input  = {"hello", "aaaaa", "aqwsdaqwedslkjhilkjhivgtftgvf", "", "aksdksscsdsascdcsss" };

        for ( int i = 0; i < input.length; i++){
            System.out.print((i+1) + ".\tInput String: ");
            System.out.println(input[i]);
            System.out.print(" \tPartitions: ");

            List<Integer> partitions = findPartitions(input[i]);

            System.out.println( partitions == null ? "Null" : partitions.toString());

        }

    }
    
}
