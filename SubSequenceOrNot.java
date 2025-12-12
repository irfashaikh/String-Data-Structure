

public class SubSequenceOrNot {
    
    static boolean subSequence (String s1 , String s2){
        int i =0 , j=0 ;
        while (i < s1.length()){
            while (j < s2.length()){
                if (s1.charAt(i) == s2.charAt(j)){
                    i++;
                    j++;
                }
                else{
                    i++;
                }
            }
        }
        if (j <s2.length()-1){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        
        String s1 = "abbaab";
        String s2 = "babb";

        System.out.println(subSequence(s1 , s2));
    }
}
