
package main;

import java.util.ArrayList;

import dao.Member;
import dao.MemberDao;
import dao.DaoFactory;

public class DaoDemo {

    public static void main(String[] args) {

        String type = "memory";

        MemberDao dao = DaoFactory.getMemberDao(type);

        if (type.equalsIgnoreCase("memory")) {

            dao.addMember(new Member("Rahul", "Ahmedabad", 3, 2500));
            dao.addMember(new Member("Priya", "Surat", 6, 4500));
            dao.addMember(new Member("Amit", "Rajkot", 3, 3000));
            dao.addMember(new Member("Neha", "Surat", 12, 8000));
        }

        ArrayList<Member> list = dao.findByCity("Surat");

        System.out.println("Surat Members:");

        for (Member m : list) {

            System.out.println("ID: " + m.getId());
            System.out.println("Name: " + m.getName());
            System.out.println("City: " + m.getCity());
            System.out.println("Plan: " + m.getPlanMonths() + " months");
            System.out.println("Fee: " + m.getFee());

            System.out.println("-------------------");
        }
    }
}
