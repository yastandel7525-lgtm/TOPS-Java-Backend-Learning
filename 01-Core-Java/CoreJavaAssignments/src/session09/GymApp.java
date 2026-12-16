package session09;


public class GymApp {
    public static void main(String[] args) {
        System.out.println("Branch: " + new RegularMember(0, "Check", "Valsad", 1500).branchName());

      
        RegularMember testFee = new RegularMember(99, "Test", "Valsad", 1500);
        testFee.setMonthlyFee(450);  
        testFee.setMonthlyFee(1800);  
        double baseFee = 1500;

       
        Member m1 = new RegularMember(101, "Aarav", "Valsad", baseFee);
        StudentMember s1 = new StudentMember(102, "Riya", "Vapi", baseFee, "Vapi Engg College");
        StudentMember s2 = new StudentMember(103, "Kabir", "Navsari", baseFee, "Navsari Science College");
        PremiumMember p1 = new PremiumMember(104, "Meera", "Surat", baseFee, 12, "Coach Vikram");
        PremiumMember p2 = new PremiumMember(105, "Dev", "Valsad", baseFee, 18, "Coach Neha");
        VipMember v1 = new VipMember(106, "Ananya", "Mumbai", baseFee, 5, "Coach Arjun", true);

        s1.showCollege();
        s2.showCollege();

        Member[] members = { m1, s1, s2, p1, p2, v1 };

        System.out.println("\n--- Member Cards & Monthly Charges ---");
        double memberChargeTotal = 0;
        Member highestPayer = members[0];

        for (Member m : members) {
            m.showCard();
            double charge = m.monthlyCharge();
            System.out.println("  Monthly Charge: ₹" + charge);
            memberChargeTotal += charge;
            if (charge > highestPayer.monthlyCharge()) {
                highestPayer = m;
            }
        }

        System.out.println("\nTotal Monthly Charges (6 members): ₹" + memberChargeTotal);
        System.out.println("Highest Paying Member: " + highestPayer.getName());

       
        System.out.println("\n--- 3-Month Renewals ---");
        for (Member m : members) {
            System.out.println(m.getName()
                    + " | No coupon: ₹" + m.renewalAmount(3)
                    + " | GYM10: ₹" + m.renewalAmount(3, "GYM10")
                    + " | gym10: ₹" + m.renewalAmount(3, "gym10"));
        }

        
        LockerRental r1 = new LockerRental(201, "Karan");
        LockerRental r2 = new LockerRental(202, "Pooja");

        Billable[] bills = { m1, s1, s2, p1, p2, v1, r1, r2 };
        double grandTotal = 0;

        System.out.println("\n--- All Billable Items ---");
        for (Billable b : bills) {
            System.out.println(b.billLabel() + " -> ₹" + b.monthlyCharge());
            grandTotal += b.monthlyCharge();
        }
        System.out.println("Grand Total (Members + Rentals): ₹" + grandTotal);
    }
}
