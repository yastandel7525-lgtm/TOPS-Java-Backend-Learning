package session15;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BackupOrders {
    public static void main(String[] args) {
        FileInputStream in = null;
        FileOutputStream out = null;

        try {
            in = new FileInputStream("tiffin_orders.txt");
            out = new FileOutputStream("tiffin_backup.txt");

            int data = in.read();
            while (data != -1) {
                out.write(data);
                data = in.read();
            }
            System.out.println("Backup done");
        } catch (IOException e) {
            System.out.println("Backup error: " + e.getMessage());
        } finally {
            try {
                if (in != null) in.close();
                if (out != null) out.close();
            } catch (IOException e) {
                System.out.println("Close error");
            }
        }
    }
}