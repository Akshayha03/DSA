package Array;

import java.util.*;

public class The_Valid_Parantheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parantheses = sc.nextLine();
        boolean valid = response(parantheses);
        System.out.println(valid);
    }

    private static boolean response(String parantheses) {
        int n = parantheses.length();
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            char cr = parantheses.charAt(i);
            if (cr == '(') {
                stack.add(cr);
            } else if (cr == ')') {
                if (stack.isEmpty())
                    return false;
                if (stack.peek() == '(' && cr == ')') {
                    stack.pop();
                }
            }
        }
     return stack.isEmpty();
    }
}
