import java.util.Arrays;

public class AnagrameOrNot {
    
    static boolean anagrame (String str , String str2 ){          // O(nlogn) Time

        if (str.length() != str2.length()){
            return false;
        }

        char a[] = str.toCharArray();               // Store string into array of character
        Arrays.sort(a);                               // sort the array.

        char b[] = str2.toCharArray();               
        Arrays.sort(b);

        String s1 = new String(a);                     // Make string of sorted character.
        String s2 = new String(b);                      // // Make string of sorted character.

        return s1.equals(s2);
    }


    static boolean BetterSolution (String str , String str2){    // O(n) Time Complexity.

        int ch = 256;
        if (str.length() != str2.length()){
            return false;
        }

        int count [] = new int[ch];

        for (int i=0 ; i<str.length(); i++){
            count [str.charAt(i)]++;             // Increase count of each character in first string.
            count [str2.charAt(i)]--;
        }

        for (int i=0 ; i<ch ; i++){
            if (count[i] != 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "abaac";
        String str2 = "aacba";

        System.out.println(anagrame(str, str2));
    }
}
