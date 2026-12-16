package session02;

public class TicketFare {
	public static void main(String[] args) {
		
		String passanger_name ="Yoohan";
		int age = 62;
		int distance = 340;
		double fare_per_km = 1.45;
		boolean senior_citizen = true;
		
		System.out.println("age: " + age);
		System.out.println("distance: " + distance);
		System.out.println("fare per km: " + fare_per_km);
		System.out.println("senior citizen: " + senior_citizen);

	
		int distance2 = 340;
		double fare_per_km2 = 1.45;
		double base_fare2 = distance2 * fare_per_km2;
		double reservation_charge2 = 40;
		double superfast_charge2 = distance2 > 300 ? 30 : 0;
		double total_fare2 = base_fare2 + reservation_charge2 + superfast_charge2;
		
		double gst2 = total_fare2 * 0.05;
		double final_fare2 = total_fare2 + gst2;
		
		System.out.println("distance: " + distance2);
		System.out.println("base fare: " + base_fare2);
		System.out.println("reservation charge: " + reservation_charge2);
		System.out.println("superfast charge: " + superfast_charge2);
		System.out.println("gst: " + gst2);
		System.out.println("final fare: " + final_fare2);


		int age3 = 62;

		int distance3 = 340;

		double fare_per_km3 = 1.45;

		boolean senior_citizen3 = true;

		boolean eligible3 = age3 >= 60 && senior_citizen3;

		double base_fare3 = distance3 * fare_per_km3;

		double concession3 = eligible3 ? base_fare3 * 0.40 : 0;

		double final_base_fare3 = base_fare3 - concession3;

		System.out.println("age: " + age3);

		System.out.println("distance: " + distance3);

		System.out.println("senior citizen: " + senior_citizen3);

		System.out.println("eligible: " + eligible3);

		System.out.println("base fare: " + base_fare3);

		System.out.println("concession: " + concession3);

		System.out.println("final base fare: " + final_base_fare3);

		
		int age4 = 62;

		int distance4 = 340;

		double fare_per_km4 = 1.45;

		boolean senior_citizen4 = true;

		boolean eligible4 = age4 >= 60 && senior_citizen4;

		double base_fare4 = distance4 * fare_per_km4;

		double concession4 = eligible4 ? base_fare4 * 0.40 : 0;

		double final_base_fare4 = base_fare4 - concession4;

		double reservation_charge4 = 40;

		double superfast_charge4 = distance4 > 300 ? 30 : 0;

		double total_fare4 = final_base_fare4 + reservation_charge4 + superfast_charge4;

		double gst4 = total_fare4 * 0.05;

		double final_fare4 = total_fare4 + gst4;

		int amount_cast = (int) final_fare4;

		int amount_round = (int) Math.round(final_fare4);

		System.out.println("age: " + age4);

		System.out.println("distance: " + distance4);

		System.out.println("senior citizen: " + senior_citizen4);

		System.out.println("eligible: " + eligible4);

		System.out.println("base fare: " + base_fare4);

		System.out.println("concession: " + concession4);

		System.out.println("final base fare: " + final_base_fare4);

		System.out.println("reservation charge: " + reservation_charge4);

		System.out.println("superfast charge: " + superfast_charge4);

		System.out.println("gst: " + gst4);

		System.out.println("final fare: " + final_fare4);

		System.out.println("amount after type casting: " + amount_cast);

		System.out.println("amount after rounding: " + amount_round);
	}
}