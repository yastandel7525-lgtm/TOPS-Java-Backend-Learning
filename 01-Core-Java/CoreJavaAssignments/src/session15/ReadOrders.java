package session15;

import java.io.FileReader;
import java.io.IOException;

public class ReadOrders {
    public static void main(String[] args) {
        FileReader fr = null;
        int lines = 0;

        try {
            fr = new FileReader("tiffin_orders.txt");
            int ch = fr.read();
            while (ch != -1) {
                char c = (char) ch;
                System.out.print(c);
                if (c == '\n') {
                    lines++;
                }
                ch = fr.read();
            }
            System.out.println("Total orders: " + lines);
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        } finally {
            try {
                if (fr != null) fr.close();
            } catch (IOException e) {
                System.out.println("Close error");
            }
        }
    }
}