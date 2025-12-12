
public class LeftMostNonRepeatingChar {
    
    static int BetterSolution (String s ){

        int ch = 256;
        int count [] = new int [ch];

        for (int i=0 ; i<s.length() ; i++){
            count[s.charAt(i)]++;
        }

        for (int i=0 ; i<s.length() ; i++){
            if (count[s.charAt(i)] == 1){
                return i;
            }
        }
        
        return -1;
    }
    public static void main(String[] args) {
        String s = "abcdabc";

        System.out.println(BetterSolution(s));
    }
}
