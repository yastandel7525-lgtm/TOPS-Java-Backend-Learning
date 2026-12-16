package session09;


public class RegularMember extends Member {
    public RegularMember(int memberId, String name, String city, double monthlyFee) {
        super(memberId, name, city, monthlyFee);
    }

    @Override
    public double monthlyCharge() {
        return getMonthlyFee();
    }
}