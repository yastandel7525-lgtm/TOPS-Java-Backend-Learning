package session05;


public class ScoreCard {

	public static void main(String[] args) {

	

		String[] name = {"Rahul", "Rohit", "Virat", "Hardik", "Dhoni", "Jadeja"};

		int[] runs = {45, 32, 18, 10, 25, 20};

		System.out.println("Ahmedabad Lions Score Card");

		for (int i = 0; i < name.length; i++) {

			System.out.println(name[i] + " : " + runs[i]);

		}


		

		int total = 0;

		for (int r : runs) {

			total = total + r;

		}

		System.out.println("\nTotal Runs: " + total);


		

		int max = runs[0];
		String top_scorer = name[0];

		for (int i = 0; i < runs.length; i++) {

			if (runs[i] > max) {

				max = runs[i];
				top_scorer = name[i];

			}

		}

		System.out.println("Top Scorer: " + top_scorer);
		System.out.println("Top Runs: " + max);


	

		double average = (double) total / runs.length;

		System.out.println("Average Runs: " + average);


	

		int count = 0;

		for (int i = 0; i < runs.length; i++) {

			if (runs[i] >= 30) {

				count++;

			}

		}

		System.out.println("Batters Scored 30 or More: " + count);


		

		int[][] strikersOvers = {

			    {6, 6, 6, 4, 4, 4},
			    {6, 6, 6, 4, 4, 4},
			    {6, 6, 6, 4, 4, 4},
			    {6, 6, 6, 4, 4, 4},
			    {6, 6, 6, 4, 4, 4}

			};

		int inningsTotal = 0;

		System.out.println("\nSurat Strikers Score");

		for (int i = 0; i < strikersOvers.length; i++) {

			int overTotal = 0;

			System.out.print("Over " + (i + 1) + ": ");

			for (int j = 0; j < strikersOvers[i].length; j++) {

				System.out.print(strikersOvers[i][j] + " ");

				overTotal = overTotal + strikersOvers[i][j];

			}

			System.out.println(" Total: " + overTotal);

			inningsTotal = inningsTotal + overTotal;

		}

		System.out.println("Strikers Total Runs: " + inningsTotal);


		// Task 4: Match Result

		System.out.println("\n----- Match Result -----");

		if (total > inningsTotal) {

			System.out.println("Ahmedabad Lions won by " + (total - inningsTotal) + " runs");

		}
		else if (inningsTotal > total) {

			System.out.println("Surat Strikers won by " + (inningsTotal - total) + " runs");

		}
		else {

			System.out.println("Match tied");

		}

	}

}
