
package controller;

import java.util.ArrayList;

import dao.Member;
import dao.MemberDao;
import dao.DaoFactory;
import view.MemberView;

public class MemberController {

    MemberView view;
    MemberDao dao;

    public MemberController() {

        view = new MemberView();

        dao = DaoFactory.getMemberDao("jdbc");
    }

    public void start() {

        while (true) {

            int ch = view.showMenu();

            if (ch == 1) {

                String name = view.getName();
                String city = view.getCity();
                int months = view.getPlanMonths();
                double fee = view.getFee();

                Member m = new Member(name, city, months, fee);

                dao.addMember(m);

                view.showMessage("Member added successfully");

            } else if (ch == 2) {

                String city = view.getCity();

                ArrayList<Member> list = dao.findByCity(city);

                view.showMembers(list);

            } else if (ch == 3) {

                view.showMessage("Thank you for using Gym Management System");
                break;

            } else {

                view.showMessage("Invalid choice");
            }
        }
    }
}
