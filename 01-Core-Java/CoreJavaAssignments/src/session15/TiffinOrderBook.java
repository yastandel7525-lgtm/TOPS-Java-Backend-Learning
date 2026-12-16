package session15;

import java.io.FileWriter;
import java.io.IOException;

public class TiffinOrderBook {
    public static void main(String[] args) {
        String[] orders = {
            "Asha Patel,Veg Thali,26,3640\n",
            "Rohan Verma,Deluxe Thali,20,3000\n",
            "Neha Shah,Jain Thali,25,3500\n",
            "Karan Mehta,Mini Thali,15,1500\n",
            "Pooja Nair,Veg Thali,24,3360\n",
            "Siddharth Rao,Special Thali,22,4400\n"
        };

        FileWriter fw = null;
        try {
            fw = new FileWriter("tiffin_orders.txt");
            for (int i = 0; i < orders.length; i++) {
                fw.write(orders[i]);
            }
            System.out.println("6 orders saved");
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