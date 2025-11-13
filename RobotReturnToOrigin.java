public class RobotReturnToOrigin {
    public static boolean didReturn ( String moves) {
        if (moves == null || moves.length() == 0) {
            return true;
        }
        int UD =0;
        int LR = 0;
        for ( char c : moves.toCharArray()){
            if ( c == 'U') {
                UD++;
            } else if ( c == 'D') {
                UD--;
            } else if ( c == 'L') {
                LR--;
            } else if ( c == 'R') {
                LR++;
            }
        }
     return UD == 0 && LR ==0;
    }

    public static void main ( String[] args){
        String []input  = {"ULRUDRDLR", "", "UUUUUU", "URURURLLLDDD", "UTUY2TU43DDD" };

        for ( int i = 0; i < input.length; i++){
            System.out.print((i+1) + ".\tInput Moves: ");
            System.out.println(input[i]);
            System.out.print(" \tDid the Robot return to Origin? : " + didReturn(input[i]));
            System.out.println(new String (new char[100]).replace('\0', '-') );

        }

    }
    
    
}
