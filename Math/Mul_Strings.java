package Math;
import java.util.*;
public class Mul_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        String valid = M_Strings(a, b);
        System.out.println(valid);
    }

    private static String M_Strings(String a, String b) {
        long c = Long.parseLong(a);
        long d = Long.parseLong(b);
        long mul = c * d;
        String response = Long.toString(mul);
        return response;
    }
}
