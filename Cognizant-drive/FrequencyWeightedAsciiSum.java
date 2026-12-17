// Frequency-weighted ASCII sum
import java.util.*;
public class FrequencyWeightedAsciiSum {
    static int weightedSum(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int sum = 0;
        for (Map.Entry<Character, Integer> e : map.entrySet()) {
            sum += e.getValue() * (int) e.getKey();
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(weightedSum("aab"));
        System.out.println(weightedSum("programming"));
        System.out.println(weightedSum("Hello"));
    }
}