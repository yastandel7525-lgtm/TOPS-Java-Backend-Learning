package session18;

public class ParkingMeter implements Runnable {
    String bayName;
    int ratePerTick;
    int delayMillis;
    int fee = 0;

    public ParkingMeter(String bayName, int ratePerTick, int delayMillis) {
        this.bayName = bayName;
        this.ratePerTick = ratePerTick;
        this.delayMillis = delayMillis;
    }

    public int getFee() {
        return fee;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(delayMillis);
            } catch (InterruptedException e) {
                System.out.println("Error");
            }
            fee += ratePerTick;
            System.out.println(bayName + " fee: ₹" + fee);
        }
    }
}