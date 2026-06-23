package hardening_tests;

import com.netflix.zuul.util.JsonUtility;
import java.util.HashMap;
import java.util.Map;

public class JsonUtility_CircularReference_High {
    public static void main(String[] args) {
        Map<String, Object> circularMap = new HashMap<>();
        circularMap.put("a", "b");
        circularMap.put("self", circularMap);

        System.out.println("Attempting to call JsonUtility.jsonFromMap() with circular reference...");
        String result = JsonUtility.jsonFromMap(circularMap);
        System.out.println("Result: " + result);
        if (result.contains("circular reference")) {
            System.out.println("SUCCESS: Circular reference detected and handled!");
        } else {
            System.out.println("FAILURE: Circular reference NOT detected or handled incorrectly.");
        }
    }
}
