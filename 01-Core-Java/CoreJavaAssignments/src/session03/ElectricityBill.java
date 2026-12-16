package session03;

public class ElectricityBill {
	public static void main(String[] args) {

		String consumer_name = "Yoohan";
		int units = 80;
		char category = 'H';
		boolean summer = false;
		boolean paidWithinDue = true;

		double energy_charge = 0;
		double fixed_charge = 0;
		double peak_load_surcharge = 0;

		if (units <= 100) {
			energy_charge = units * 3.00;
		} else if (units <= 250) {
			energy_charge = (100 * 3.00) + (units - 100) * 4.60;
		} else {
			energy_charge = (100 * 3.00) + (150 * 4.60) + (units - 250) * 6.80;
		}

		switch (category) {
			case 'H':
				fixed_charge = 30;
				break;
			case 'S':
				fixed_charge = 90;
				break;
			case 'F':
				fixed_charge = 250;
				break;
			default:
				System.out.println("Unknown category");
				fixed_charge = 0;
		}

	
		if ((category == 'S' || category == 'F') && summer) {
			if (units > 500) {
				peak_load_surcharge = 150;
			}
		}

	
		double total_bill = energy_charge + fixed_charge + peak_load_surcharge;
		double discount = paidWithinDue ? total_bill * 0.05 : 0.0;
		double final_bill = total_bill - discount;

		System.out.println("consumer name: " + consumer_name);
		System.out.println("units consumed: " + units);
		System.out.println("category: " + category);
		System.out.println("summer: " + summer);
		System.out.println("paid within due: " + paidWithinDue);
		System.out.println("energy charge: " + energy_charge);
		System.out.println("fixed charge: " + fixed_charge);
		System.out.println("peak load surcharge: " + peak_load_surcharge);
		System.out.println("total bill: " + total_bill);
		System.out.println("discount: " + discount);
		System.out.println("final bill: " + final_bill);
	}
}