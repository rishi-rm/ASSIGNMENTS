import java.util.LinkedHashMap;
import java.util.Map;

public class Question4 {
    public static void main(String[] args) {
        int[] arr = {4, 5, 1, 2, 0, 4};
        Map<Integer, Integer> map = new LinkedHashMap<>();

        for (int value : arr)
            map.put(value, map.getOrDefault(value, 0) + 1);

        for (int value : arr) {
            if (map.get(value) == 1) {
                System.out.print("First non-repeating element: " + value);
                return;
            }
        }
        System.out.print("No non-repeating element found");
    }
}
