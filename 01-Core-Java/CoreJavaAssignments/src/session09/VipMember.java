package session09;

public class VipMember extends PremiumMember {
    private boolean hasSteamAccess;

    public VipMember(int memberId, String name, String city, double baseFee, int lockerNumber, String trainerName, boolean hasSteamAccess) {
        super(memberId, name, city, baseFee + 400, lockerNumber, trainerName);
        this.hasSteamAccess = hasSteamAccess;
    }

    public boolean isHasSteamAccess() {
        return hasSteamAccess;
    }

    public void setHasSteamAccess(boolean hasSteamAccess) {
        this.hasSteamAccess = hasSteamAccess;
    }

    @Override
    public void showCard() {
        super.showCard();
        System.out.println("  VIP | Code: " + membershipCode() + " | Steam Access: " + hasSteamAccess);
    }

    @Override
    public double monthlyCharge() {
        return super.monthlyCharge() + 250;
    }
}