package session04;

import java.util.Scanner;

public class MaintenanceRegister {
	public static void main(String[] args) {
	

		int amount;
		int total = 0;
		System.out.println("Monthly Maintenance");

		for (int i = 1; i <= 12; i++) {
			if (i <= 6) {
				amount = 1800;
			} else {
				amount = 2000;
			}
			total = total + amount;

			System.out.println("Month: " + i + " Amount: " + amount + " Total: " + total);
		}



		int arrears = 28000;
		int payment = 2500;
		int count = 0;

		System.out.println("\nArrears Payment");

		while (arrears > 0) {
			arrears = arrears - payment;
			count++;
			System.out.println("Balance: " + arrears);
		}
		System.out.println("Months: " + count);
		System.out.println("Overpaid: " + (arrears * -1));



		int totalDemand = 0;
		int flat_no;
		int flat_amount;

		System.out.println("\nMaintenance Demand");

		for (int floor = 1; floor <= 3; floor++) {

			for (int flat = 1; flat <= 4; flat++) {
				flat_no = (floor * 100) + flat;
				if (flat_no % 100 == 4) {
					continue;
				}
				if (floor == 3) {
					flat_amount = 2200;
				} else {
					flat_amount = 1800;
				}
				totalDemand = totalDemand + flat_amount;
				System.out.println("Flat No: " + flat_no + " Amount: " + flat_amount);
				if (totalDemand > 15000) {
					break;
				}
			}

			if (totalDemand > 15000) {
				break;
			}
		}

		System.out.println("Total Demand: " + totalDemand);

	

		Scanner sc = new Scanner(System.in);

		int received;
		int collected = 0;

		System.out.println("\nPayment Collection");

		do {
			System.out.println("Enter amount received (0 to stop)");
			received = sc.nextInt();
			collected = collected + received;
			System.out.println("Total Collected: " + collected);
		} while (received != 0);

		int pending = totalDemand - collected;

		System.out.println("Total Demand: " + totalDemand);
		System.out.println("Total Collected: " + collected);
		System.out.println("Pending Amount: " + pending);

		sc.close();
	}
}