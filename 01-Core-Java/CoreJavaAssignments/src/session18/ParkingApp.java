package session18;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ParkingApp {
    public static void main(String[] args) {

        // Task 1 and Task 2
        ParkingMeter m1 = new ParkingMeter("Bay-1", 10, 400);
        Thread t1 = new Thread(m1);

        System.out.println(t1.getState());
        t1.start();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            System.out.println("Error");
        }
        System.out.println(t1.getState());

        try {
            t1.join();
        } catch (InterruptedException e) {
            System.out.println("Error");
        }
        System.out.println(t1.getState());

        // Task 3 and Task 4
        ArrayList<ParkingMeter> meters = new ArrayList<>();
        ArrayList<Thread> threads = new ArrayList<>();

        meters.add(new ParkingMeter("Bay-1", 10, 1000));
        meters.add(new ParkingMeter("Bay-2", 15, 1500));
        meters.add(new ParkingMeter("Bay-3", 20, 2000));

        for (int i = 0; i < meters.size(); i++) {
            Thread t = new Thread(meters.get(i));
            threads.add(t);
            t.start();
        }

        for (int i = 0; i < threads.size(); i++) {
            try {
                threads.get(i).join();
            } catch (InterruptedException e) {
                System.out.println("Error");
            }
        }

        int total = 0;
        try {
            FileWriter fw = new FileWriter("parking_summary.txt");
            for (int i = 0; i < meters.size(); i++) {
                ParkingMeter m = meters.get(i);
                total += m.getFee();
                fw.write(m.bayName + " fee: ₹" + m.getFee() + "\n");
            }
            fw.write("Total collected: ₹" + total + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("File error");
        }

        System.out.println("Total collected: ₹" + total);
    }
}