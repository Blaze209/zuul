package hardening_tests;

import com.netflix.zuul.netty.server.ClientRequestReceiver;
import java.lang.reflect.Method;
import java.net.URISyntaxException;

public class ClientRequestReceiver_PathTraversal_High {

    private static String invokeHandlePathTraversal(String uri) throws Exception {
        Method method = ClientRequestReceiver.class.getDeclaredMethod("handlePathTraversal", String.class);
        method.setAccessible(true);
        try {
            ClientRequestReceiver instance = new ClientRequestReceiver(null);
            return (String) method.invoke(instance, uri);
        } catch (java.lang.reflect.InvocationTargetException e) {
            if (e.getCause() instanceof URISyntaxException) {
                throw (URISyntaxException) e.getCause();
            }
            throw e;
        }
    }

    public static void main(String[] args) throws Exception {
        String[] payloads = {
            "/foo/bar/../..//etc/passwd",
            "/foo/bar/%2e%2e/%2e%2e/etc/passwd",
            "/foo/bar/..\\..\\etc/passwd",
            "/%2e%2e%2f%2e%2e%2fetc/passwd"
        };

        for (String payload : payloads) {
            System.out.println("Testing payload: " + payload);
            try {
                String result = invokeHandlePathTraversal(payload);
                System.out.println("Result: " + result);
                if (result.contains("/etc/passwd")) {
                     System.out.println("FAILURE: Path traversal payload bypassed handlePathTraversal!");
                } else {
                     System.out.println("SUCCESS: Payload was blocked/normalized safely.");
                }
            } catch (URISyntaxException e) {
                System.out.println("SUCCESS: Caught expected URISyntaxException: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Caught unexpected exception: " + e);
                e.printStackTrace();
            }
            System.out.println("---");
        }
    }
}
