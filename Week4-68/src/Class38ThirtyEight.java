
import java.util.HashMap;

public class Class38ThirtyEight  {

    public static boolean isEmpty(HashMap<?, ?> map) {
        return map.isEmpty();
    }

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        System.out.println("Before check: " + map);

        boolean result = isEmpty(map);

        System.out.println("After check:  " + result);
    }
}
