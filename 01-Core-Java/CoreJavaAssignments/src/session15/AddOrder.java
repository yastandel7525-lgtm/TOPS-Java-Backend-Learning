package session15;

import java.io.FileWriter;
import java.io.IOException;

public class AddOrder {
    public static void main(String[] args) {
        String order = "Vikram Joshi,Veg Thali,20,2800\n";

        FileWriter fw = null;
        try {
            fw = new FileWriter("tiffin_orders.txt", true);
            fw.write(order);
            System.out.println("Order added");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            try {
                if (fw != null) fw.close();
            } catch (IOException e) {
                System.out.println("Close error");
            }
        }
    }
}