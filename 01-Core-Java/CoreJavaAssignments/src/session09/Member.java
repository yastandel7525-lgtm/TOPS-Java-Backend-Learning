package session09;

public abstract class Member implements Billable {
    private int memberId;
    private String name;
    private String city;
    private double monthlyFee;

    public Member(int memberId, String name, String city, double monthlyFee) {
        this.memberId = memberId;
        this.name = name;
        this.city = city;
        this.monthlyFee = monthlyFee;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        if (monthlyFee < 500 || monthlyFee > 5000) {
            System.out.println("Invalid fee");
        } else {
            this.monthlyFee = monthlyFee;
        }
    }

    protected String membershipCode() {
        return "GYM-" + memberId;
    }

    String branchName() {
        return "Valsad Central Branch";
    }

    public void showCard() {
        System.out.println("[" + membershipCode() + "] " + name + " (" + city + ") - Fee: ₹" + monthlyFee);
    }

    public double renewalAmount(int months) {
        return months * monthlyCharge();
    }

    public double renewalAmount(int months, String couponCode) {
        double total = months * monthlyCharge();
        if ("GYM10".equals(couponCode)) {
            return total * 0.90;
        }
        return total;
    }

    @Override
    public String billLabel() {
        return membershipCode() + " - " + name;
    }

    @Override
    public abstract double monthlyCharge();
}