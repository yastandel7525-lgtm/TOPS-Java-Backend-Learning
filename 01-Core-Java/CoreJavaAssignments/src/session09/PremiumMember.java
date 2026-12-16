package session09;

public class PremiumMember extends Member {
    private int lockerNumber;
    private String trainerName;

    public PremiumMember(int memberId, String name, String city, double baseFee, int lockerNumber, String trainerName) {
        super(memberId, name, city, baseFee + 800);
        this.lockerNumber = lockerNumber;
        this.trainerName = trainerName;
    }

    public int getLockerNumber() {
        return lockerNumber;
    }

    public void setLockerNumber(int lockerNumber) {
        this.lockerNumber = lockerNumber;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    @Override
    public void showCard() {
        super.showCard();
        System.out.println("  Premium | Code: " + membershipCode() + " | Locker: #" + lockerNumber + " | Trainer: " + trainerName);
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee() + 150;
    }
}