

class PalindromeString {

    static boolean palindromeOrNot (String s){               // Base case -> O(1)
        int first = 0;                                       // Worst case -> O(n)
        int end = s.length()-1;

        while(first <= end){
            if (s.charAt(first) != s.charAt(end)){
                return false;
            }
            first++;
            end--;
        }
        return true;
    }


    static boolean reverseString (String s ){
        StringBuilder res = new StringBuilder(s);           // O(n) Time Complexity and Auxilary Space as well.
        res.reverse();
        return (s.equals(res.toString()));
    }
 

    public static void main(String[] args) {
        
        String s = "abba";
        System.out.println(reverseString(s));
    }
}