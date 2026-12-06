
import java.util.HashMap;

public class SimpleRequest {

    private String method;
    private String path;
    private HashMap<String, String> params;

    public SimpleRequest(String requestLine) {

        params = new HashMap<>();

        String[] requestParts = requestLine.split("\\s+");

        method = requestParts[0];

        String[] urlParts = requestParts[1].split("\\?", 2);

        path = urlParts[0];

        if (urlParts.length > 1) {

            String queryString = urlParts[1];

            String[] pairs = queryString.split("&", -1);

            for (String pair : pairs) {

                String[] keyValue = pair.split("=", 2);

                String key = keyValue[0];

                String value = "";

                if (keyValue.length > 1) {
                    value = keyValue[1];
                }

                params.put(key, value);
            }
        }
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getParam(String name) {
        return params.get(name);
    }

    public static void main(String[] args) {

        SimpleRequest r1 = new SimpleRequest(
            "GET /search?keyword=java&category=fiction HTTP/1.1"
        );

        SimpleRequest r2 = new SimpleRequest(
            "GET /books.html HTTP/1.1"
        );

        SimpleRequest r3 = new SimpleRequest(
            "GET /search?keyword= HTTP/1.1"
        );

        System.out.println("Request 1:");
        System.out.println("Method: " + r1.getMethod());
        System.out.println("Path: " + r1.getPath());
        System.out.println("Keyword: " + r1.getParam("keyword"));
        System.out.println("Category: " + r1.getParam("category"));

        System.out.println("\nRequest 2:");
        System.out.println("Method: " + r2.getMethod());
        System.out.println("Path: " + r2.getPath());
        System.out.println("Keyword: " + r2.getParam("keyword"));

        System.out.println("\nRequest 3:");
        System.out.println("Method: " + r3.getMethod());
        System.out.println("Path: " + r3.getPath());
        System.out.println("Keyword: [" + r3.getParam("keyword") + "]");
    }
}
