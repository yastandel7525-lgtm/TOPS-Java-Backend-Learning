package session09;

public class LockerRental implements Billable {
    private int lockerId;
    private String renterName;

    public LockerRental(int lockerId, String renterName) {
        this.lockerId = lockerId;
        this.renterName = renterName;
    }

    @Override
    public double monthlyCharge() {
        return 300.0;
    }

    @Override
    public String billLabel() {
        return "Locker #" + lockerId + " (" + renterName + ")";
    }
}