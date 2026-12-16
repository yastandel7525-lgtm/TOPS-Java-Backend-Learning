package session14;

public class PgDesk {

    static void validateAge(int age) throws InvalidAgeException {
        if (age < 17 || age > 60) {
            throw new InvalidAgeException(age);
        }
    }

    public static void main(String[] args) {

      
        PgRoom r = new PgRoom(101, 2, 0);
        for (int i = 1; i <= 3; i++) {
            try {
                r.allotBed();
                System.out.println("Bed allotted");
            } catch (RoomFullException e) {
                System.out.println(e.getMessage());
            }
        }

     
        int[] ages = {16, 21, 61};
        for (int i = 0; i < ages.length; i++) {
            try {
                validateAge(ages[i]);
                System.out.println("Valid age: " + ages[i]);
            } catch (InvalidAgeException e) {
                System.out.println("Age " + e.getAge() + " is not allowed (17 to 60)");
            }
        }

      
        PgRoom r1 = new PgRoom(101, 2, 0);
        PgRoom r2 = new PgRoom(102, 1, 0);

        String[] apps = {
            "101:20",
            "102:22",
             "101:15",
            "102:25",
            "abc:19",
            "102",
            "101:23",
            "101:24"
        };

        int allotted = 0;
        int full = 0;
        int badAge = 0;
        int badNum = 0;
        int noAge = 0;

        for (int i = 0; i < apps.length; i++) {
            try {
                String[] parts = apps[i].split(":");
                int room = Integer.parseInt(parts[0]);
                int age = Integer.parseInt(parts[1]);

                validateAge(age);

                if (room == 101) {
                    r1.allotBed();
                } else {
                    r2.allotBed();
                }

                allotted++;
                System.out.println("Allotted: " + apps[i]);
            } catch (RoomFullException e) {
                full++;
                System.out.println(e.getMessage());
            } catch (InvalidAgeException e) {
                badAge++;
                System.out.println("Age " + e.getAge() + " is not allowed (17 to 60)");
            } catch (NumberFormatException e) {
                badNum++;
                System.out.println("Bad number: " + apps[i]);
            } catch (ArrayIndexOutOfBoundsException e) {
                noAge++;
                System.out.println("Missing age: " + apps[i]);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Application " + (i + 1) + " processed");
            }
        }

        System.out.println("Allotted: " + allotted);
        System.out.println("Room full: " + full);
        System.out.println("Invalid age: " + badAge);
        System.out.println("Bad number: " + badNum);
        System.out.println("Missing age: " + noAge);
    }
}

