

public class LeftMostOccurance {                    // Worst case Time Complexity O(n2).
    
    static int repeat (String s ){

        for (int i=0 ; i<s.length()-1 ; i++){
            for (int j= i+1 ; j<s.length() ; j++){
                if (s.charAt(i) == s.charAt(j)){
                    return i;
                }
            }
        }
        return -1;
    }

    static int BetterSolution (String s){
        int ch = 256;

        char count [] = new char[ch];
        for (int i=0 ; i<s.length() ; i++){
            count [s.charAt(i)]++;
        }

        for (int i=0 ; i<s.length(); i++){
            if (count[s.charAt(i)] > 1 ){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String s = "abdcjjn";

        System.out.println(BetterSolution(s));
    }
}
