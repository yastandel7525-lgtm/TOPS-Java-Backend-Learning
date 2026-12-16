package session16;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class FestRegistration {
    public static void main(String[] args) {

     
        List<Participant> list = new ArrayList<>();
        list.add(new Participant("FEST-101", "Aarav", "St Xaviers Mumbai", "Quiz", 200));
        list.add(new Participant("FEST-102", "Riya", "LD College Ahmedabad", "Debate", 150));
        list.add(new Participant("FEST-103", "Kabir", "Christ College Bangalore", "Dance", 300));
        list.add(new Participant("FEST-104", "Meera", "Fergusson Pune", "Quiz", 200));
        list.add(new Participant("FEST-105", "Rohan", "Hindu College Delhi", "Debate", 250));
        list.add(new Participant("FEST-106", "Ananya", "Loyola Chennai", "Dance", 400));
        list.add(new Participant("FEST-107", "Dev", "NMIMS Mumbai", "Quiz", 100));
        list.add(new Participant("FEST-108", "Simran", "DAV Chandigarh", "Dance", 350));

        for (Participant p : list) {
            System.out.println(p);
        }


        list.add(0, new Participant("FEST-109", "Karan", "SRCC Delhi", "Quiz", 200));
        System.out.println("Size: " + list.size());
        for (Participant p : list) {
            System.out.println(p);
        }

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).name.equals("Meera")) {
                list.remove(i);
                break;
            }
        }
        System.out.println("Size: " + list.size());
        for (Participant p : list) {
            System.out.println(p);
        }

        list.set(1, new Participant("FEST-101", "Aarav", "St Xaviers Mumbai", "Dance", 300));
        System.out.println("Size: " + list.size());
        for (Participant p : list) {
            System.out.println(p);
        }

        List<Participant> regList = new ArrayList<>();
        HashSet<String> ids = new HashSet<>();
        HashSet<String> colleges = new HashSet<>();

        Participant[] arr = {
            new Participant("FEST-201", "Aarav", "St Xaviers Mumbai", "Quiz", 200),
            new Participant("FEST-202", "Riya", "LD College Ahmedabad", "Debate", 150),
            new Participant("FEST-203", "Kabir", "Christ College Bangalore", "Dance", 500),
            new Participant("FEST-201", "Neha", "St Xaviers Mumbai", "Quiz", 200),
            new Participant("FEST-204", "Meera", "Fergusson Pune", "Debate", 250),
            new Participant("FEST-205", "Rohan", "Hindu College Delhi", "Dance", 300),
            new Participant("FEST-203", "Amit", "Christ College Bangalore", "Dance", 500),
            new Participant("FEST-206", "Ananya", "Loyola Chennai", "Quiz", 400),
            new Participant("FEST-207", "Dev", "NMIMS Mumbai", "Debate", 100),
            new Participant("FEST-208", "Simran", "DAV Chandigarh", "Dance", 350)
        };

        for (int i = 0; i < arr.length; i++) {
            if (ids.add(arr[i].participantId)) {
                regList.add(arr[i]);
                colleges.add(arr[i].college);
            } else {
                System.out.println("Duplicate ID: " + arr[i].participantId);
            }
        }

        int total = 0;
        Participant max = regList.get(0);

        for (Participant p : regList) {
            total += p.fee;
            if (p.fee > max.fee) {
                max = p;
            }
        }

        System.out.println("Distinct colleges: " + colleges.size());
        System.out.println("Final registrations: " + regList.size());
        System.out.println("Total fees: " + total);
        System.out.println("Highest fee: " + max.name + " " + max.fee);
    }
}