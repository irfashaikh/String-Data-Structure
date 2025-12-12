import java.util.Arrays;

class AnagramThreeString {

    static String anagrame (String s1 , String s2 , String s3){

        String result = "";

        char [] arr1 = s1.toCharArray();
        char [] arr2 = s2.toCharArray();
        char [] arr3 = s3.toCharArray();                  
        
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        Arrays.sort(arr3);

        if (Arrays.equals(arr1, arr2) && Arrays.equals(arr2, arr3)){
            result = "YES";
        }
        else{
            result = "NO";
        }

        return result;
    }



    public static void main(String[] args) {
        
        String s1 = "dog";
        String s2 = "god";
        String s3 = "ogd";

        System.out.println(anagrame (s1 , s2 , s3));        
    }
}