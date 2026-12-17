// Count names satisfying conditions
import java.util.*;
public class CountNames {
    static int countNames(String[] names) {
        int count = 0;
        for (String name : names) {
            if (name.length() < 4) {
                continue;
            }
            char first = Character.toLowerCase(name.charAt(0));
            char last = Character.toLowerCase(name.charAt(name.length() - 1));
            boolean startsWithVowel = first == 'a' || first == 'e' || first == 'i' || first == 'o' || first == 'u';
            boolean endsWithVowel = last == 'a' || last == 'e' || last == 'i' || last == 'o' || last == 'u';
            if (startsWithVowel && !endsWithVowel) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String[] names = {"Aman", "Rohit", "Anita", "Esha", "Omar", "Uma"};
        System.out.println(countNames(names));
    }
}