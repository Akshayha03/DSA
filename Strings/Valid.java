package Strings;
import java.util.*;
public class Valid {
    public static void main(String[] args) {
        String s = "(()())()()";

        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c=='('){
                st.add(c);
            }else{
            if(st.empty()) {
                System.out.println("Iv");
                return;
            }
            char data = st.peek();
            if((c==')' && data=='(')){
                st.pop();
            }
            // }else{
            //     System.out.println("Iv");
            //     return;
            // }
        }   
        }
        if(st.empty()) {
            System.out.println("V");
        }else{
            System.out.println("Iv");
        }
    }
}
