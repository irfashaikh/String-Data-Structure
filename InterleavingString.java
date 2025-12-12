

class InterleavingString {

    static boolean isInterleave(String s1, String s2, String s3) {
        int one = 0, two = 0 ;

        if (s3.length() != s1.length()+s2.length()){
            return false;
        }
        
        for (int i=0 ; i<s3.length() ; i++){
            if (s3.charAt(i) == s1.charAt(one) && one <s1.length()){
                one++;
            }
            else if (s3.charAt(i) == s2.charAt(two) && two < s2.length()){
                two++;
            }
            else{
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        
        String s1 = "aabcc";
        String s2 = "dbbca";
        String s3 = "aadbbcbcac";

        System.out.println(isInterleave(s1, s2, s3));
    }
}