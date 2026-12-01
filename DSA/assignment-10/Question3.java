import java.util.LinkedHashMap;
import java.util.Map;

public class Question3 {
    public static void main(String[] args) {
        int[] nums = {2, 3, 2, 4, 3, 2};
        Map<Integer, Integer> map = new LinkedHashMap<>();

        for (int num : nums)
            map.put(num, map.getOrDefault(num, 0) + 1);

        for (Map.Entry<Integer, Integer> entry : map.entrySet())
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " times");
    }
}
