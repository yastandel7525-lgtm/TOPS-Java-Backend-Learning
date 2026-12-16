package session13;

public class PgDesk {

    static void validateAge(int age) throws Exception {
        if (age < 17 || age > 60) {
            throw new Exception("Age must be 17 to 60");
        }
    }

    public static void main(String[] args) {

        PgRoom r = new PgRoom(101, 2, 0);
        for (int i = 1; i <= 3; i++) {
            try {
                r.allotBed();
                System.out.println("Bed allotted in room " + r.roomNo);
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }

  
        String[] data = {"101:21", "abc:19", "102:20", "102:two", "101:18", "101:25"};
        for (int i = 0; i < data.length; i++) {
            try {
                String[] parts = data[i].split(":");
                int room = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);
                System.out.println("Room " + room + " Age " + age);
            } catch (NumberFormatException e) {
                System.out.println("Skipped bad entry: " + data[i]);
            }
        }

 
        int[] testAges = {16, 21, 61};
        for (int i = 0; i < testAges.length; i++) {
            try {
                validateAge(testAges[i]);
                System.out.println(testAges[i] + " is valid");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

       
        PgRoom r1 = new PgRoom(101, 2, 0);
        PgRoom r2 = new PgRoom(102, 1, 0);

        String[] apps = {
            "101:20",
            "102:22",
            "101:15",
            "102:25",
            "xyz:19",
            "101:23",
            "101:24"
        };

        int allotted = 0;
        int rejected = 0;

        for (int i = 0; i < apps.length; i++) {
            try {
                String[] parts = apps[i].split(":");
                int roomNo = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                validateAge(age);

                if (roomNo == 101) {
                    r1.allotBed();
                } else {
                    r2.allotBed();
                }

                allotted++;
                System.out.println("Allotted: " + apps[i]);
            } catch (Exception e) {
                rejected++;
                System.out.println("Rejected: " + apps[i] + " (" + e.getMessage() + ")");
            } finally {
                System.out.println("Application " + (i + 1) + " processed");
            }
        }

        System.out.println("Allotted: " + allotted);
        System.out.println("Rejected: " + rejected);
    }
}

/*
Output:

*/