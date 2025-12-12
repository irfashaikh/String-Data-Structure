

public class PatternSearchingAlgo {
    
    static void match (String text ,String pattern){
        int n = text.length();
        int m = pattern.length();

        for (int i=0 ; i<n-m+1 ; i++){
            for (int j=0 ; j<m ; j++){
                if (j == m-1){
                    System.out.println();
                }

                if (text.charAt(i) == pattern.charAt(j)){
                    i++;
                    j++;
                }
                else{
                    i++;
                }
            }
        }
    }

    public static void main(String[] args) {
        String text = "geeksforgeeks";
        String pattern = "eks";

        match (text , pattern);
    }
}
