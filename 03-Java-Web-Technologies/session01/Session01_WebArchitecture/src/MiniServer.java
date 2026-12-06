
import java.util.HashMap;
import java.time.LocalDate;
import java.util.Scanner;

public class MiniServer {

    private HashMap<String, String> pages;

    public MiniServer() {

        pages = new HashMap<>();

        pages.put("/index.html",
            "Welcome to Sunshine Library\nOpening Hours: 9 AM to 8 PM");

        pages.put("/books.html",
            "Sunshine Library Book List\nTotal Books: 6");
    }

    public String handle(SimpleRequest request) {

        String path = request.getPath();

        if (pages.containsKey(path)) {

            return "200 OK\n" + pages.get(path);
        }

        else if (path.equals("/today")) {

            String name = request.getParam("name");

            if (name == null || name.trim().isEmpty()) {
                name = "Guest";
            }

            LocalDate today = LocalDate.now();

            return "200 OK\nHello " + name
                    + "\nToday's Date: " + today;
        }

        else {

            return "404 Not Found\nPage not found";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MiniServer server = new MiniServer();

        System.out.println("Mini Server Started");

        while (true) {

            System.out.print("\nEnter Request: ");

            String line = sc.nextLine();

            if (line.equalsIgnoreCase("exit")) {
                System.out.println("Server Stopped");
                break;
            }

            SimpleRequest request = new SimpleRequest(line);

            String response = server.handle(request);

            System.out.println(response);
        }

        sc.close();
    }
}

