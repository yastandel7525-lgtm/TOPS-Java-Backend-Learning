package session12;

public class PasswordChecker {
    public static void main(String[] args) {

        String[] users = {"yoohan", "aarav", "riya", "kabir", "meera", "dev"};
        String[] passes = {"abc123", "Pass@123", "VeryLongPassword12345!", "password123", "admin@123", "Dev#2026"};

        System.out.println("Task 1 and Task 2");
        for (int i = 0; i < users.length; i++) {
            String u = users[i];
            String p = passes[i];

            if (p.length() < 8) {
                System.out.println(u + " - Rejected: too short");
            } else if (p.length() > 16) {
                System.out.println(u + " - Rejected: too long");
            } else if (p.equals("password123") || p.equals("admin@123")) {
                System.out.println(u + " - Rejected: weak/common password");
            } else {
                boolean upper = false;
                boolean digit = false;
                boolean special = false;

                for (int j = 0; j < p.length(); j++) {
                    char ch = p.charAt(j);
                    if (Character.isUpperCase(ch)) {
                        upper = true;
                    }
                    if (Character.isDigit(ch)) {
                        digit = true;
                    }
                    if (!Character.isLetterOrDigit(ch)) {
                        special = true;
                    }
                }

                int count = 0;
                if (upper) count++;
                if (digit) count++;
                if (special) count++;

                String level = "Weak";
                if (count == 2) {
                    level = "Medium";
                } else if (count == 3) {
                    level = "Strong";
                }

                System.out.println(u + " - Accepted (" + level + ")");
            }
        }

        
        for (int i = 0; i < users.length - 1; i++) {
            for (int j = 0; j < users.length - 1 - i; j++) {
                if (users[j].compareTo(users[j + 1]) > 0) {
                    String tempU = users[j];
                    users[j] = users[j + 1];
                    users[j + 1] = tempU;

                    String tempP = passes[j];
                    passes[j] = passes[j + 1];
                    passes[j + 1] = tempP;
                }
            }
        }

        StringBuilder sbReport = new StringBuilder();
        sbReport.append("\nTask 3 - Sorted List\n");
        for (int i = 0; i < users.length; i++) {
            String name = users[i];
            String firstCap = name.substring(0, 1).toUpperCase() + name.substring(1);
            sbReport.append(firstCap).append(" : ").append(passes[i]).append("\n");
        }
        System.out.print(sbReport.toString());

      
        int n = 3000;

        long t1Start = System.nanoTime();
        String s = "";
        for (int i = 1; i <= n; i++) {
            s = s + "Line " + i + "\n";
        }
        long t1End = System.nanoTime();
        double timeString = (t1End - t1Start) / 1000000.0;

        long t2Start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append("Line ").append(i).append("\n");
        }
        long t2End = System.nanoTime();
        double timeBuilder = (t2End - t2Start) / 1000000.0;

        long t3Start = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 1; i <= n; i++) {
            sbf.append("Line ").append(i).append("\n");
        }
        long t3End = System.nanoTime();
        double timeBuffer = (t3End - t3Start) / 1000000.0;

        System.out.println("\nTask 4 - Timing (ms)");
        System.out.println("String (+=): " + timeString);
        System.out.println("StringBuilder: " + timeBuilder);
        System.out.println("StringBuffer: " + timeBuffer);
    }
}
