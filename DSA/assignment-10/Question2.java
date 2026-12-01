import java.util.LinkedHashSet;
import java.util.Set;

public class Question2 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        int[] b = {3, 4, 5, 6};
        Set<Integer> set = new LinkedHashSet<>();

        for (int value : a)
            set.add(value);

        System.out.print("Common elements: ");
        for (int value : b) {
            if (set.remove(value))
                System.out.print(value + " ");
        }
    }
}
