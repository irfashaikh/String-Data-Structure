import java.util.Stack;

public class ReverseWordsInString {
    
    static String Reverse (String s){
        s = s+" ";
        int start = 0;
        Stack <String> stack = new Stack<>();

        for (int i=0 ; i<s.length() ; i++){
            if (s.charAt(i) == ' '){
                stack.push(s.substring(start,i));
                start = i + 1 ;
            }
        }
        String string = "";
        while (!stack.isEmpty()) {
            string = string + stack.peek();
            string = string +' ';
            stack.pop(); 
        }
        
        return string;
    }

    public static void main(String[] args) {
        String s = "I Love Coding";

        System.out.println(Reverse(s));
    }
}
