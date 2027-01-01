
package view;

import java.util.Scanner;

public class MemberView {

    Scanner sc = new Scanner(System.in);

    public int showMenu() {

        System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Member");
        System.out.println("2. List Members by City");
        System.out.println("3. Exit");

        System.out.print("Enter your choice: ");

        int ch = sc.nextInt();
        sc.nextLine();

        return ch;
    }

    public String getName() {

        System.out.print("Enter member name: ");
        return sc.nextLine();
    }

    public String getCity() {

        System.out.print("Enter city: ");
        return sc.nextLine();
    }

    public int getPlanMonths() {

        System.out.print("Enter plan months: ");
        return sc.nextInt();
    }

    public double getFee() {

        System.out.print("Enter fee: ");
        return sc.nextDouble();
    }

    public void showMembers(java.util.ArrayList<dao.Member> list) {

        if (list.size() == 0) {

            System.out.println("No members found");

        } else {

            for (dao.Member m : list) {

                System.out.println("-------------------");
                System.out.println("ID: " + m.getId());
                System.out.println("Name: " + m.getName());
                System.out.println("City: " + m.getCity());
                System.out.println("Plan: " + m.getPlanMonths() + " months");
                System.out.println("Fee: " + m.getFee());
            }

            System.out.println("-------------------");
        }
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
