package Recursion;
import java.util.*;
public class Decode_String {
    public static void main(String[] args) {
        String string = "3[a2[c]]";
        String response = valid(string);
        System.out.println(response);    
    }

    private static String valid(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String curr = "";
        int num = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }
            else if (ch == '[') {
                countStack.push(num);
                stringStack.push(curr);
                num = 0;
                curr = "";
            }
            else if (ch == ']') {

                int repeat = countStack.pop();
                String prev = stringStack.pop();

                StringBuilder temp = new StringBuilder(prev);

                for (int j = 0; j < repeat; j++) {
                    temp.append(curr);
                }

                curr = temp.toString();
            }
            else {
                curr += ch;
            }
        }

        return curr;
    }
}
/*string decode(string& s, int& i)
    {
        string res="";
        int num=0;
        while(i<s.size())
        {
            char c=s[i];
            if(isdigit(c))
            {
                num=num*10+(c-'0');
                i++;
            }
            else
            if(c=='['){
                i++;
                string inner= decode(s,i);
                for(int k=0;k<num;k++){
                    res=res+inner;
                }
                num=0;
            }else if(c==']')
            {
                i++;
                return res;
            }else
            {
                res=res+c;
                i++;
            }
        }
        return res;

    }
    string decodeString(string s) {
        //3[a2[c]]

       int i=0;
       return decode(s,i);
    }
};*/