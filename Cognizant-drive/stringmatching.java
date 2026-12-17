// Input: STR = "i am a Ninja", WORDS = ["Ninja","a","am"]
// Output: [1,1,1]
import java.util.*;
// public class stringmatching {
//     public static void main(String[] args) {
//         String str = "i am a Ninja";
//         String[] words = {"Ninja", "a", "am"};

//         HashMap<String, Integer> map = new HashMap<>();
//         for (String w : str.split(" ")) {
//             map.put(w, map.getOrDefault(w, 0) + 1);
//         }
//         for (String w : words) {
//             System.out.print(map.getOrDefault(w, 0) + " ");
//         }
//     }
// }

//Input: text = "aaaa", pattern = "aa"
// Output: 3 — indices 0, 1, 2 
public class  stringmatching{
    static int count(String text, String pattern) {
        int count = 0;
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (text.substring(i, i + pattern.length()).equals(pattern)) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(count("aaaa", "aa"));
        System.out.println(count("ababcabc", "abc"));
    }
}

