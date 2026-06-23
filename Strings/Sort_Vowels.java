package Strings;
import java.util.*;

public class Sort_Vowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        // String b = sc.nextLine();
        String vow = response(a);
        System.out.println(vow);
    }

    private static String response(String a) {
        ArrayList<Integer> list = new ArrayList<>();
        for(char c : a.toCharArray()){
            if(isVowel(c)){
                int ascii = (int)c;
                list.add(ascii);
            }
        }
        Collections.sort(list);
        String response = "";
        int index = 0;
        for(char c : a.toCharArray()){
            if(isVowel(c)){
                char changing = (char) (list.get(index++) - 0);
                response+=changing;
            }else{
                response+=c;
            }
        }
        return response;
    }
    private static boolean isVowel(char c){
        return "aeiouAEIOU".indexOf(c) != -1;
    }
}
