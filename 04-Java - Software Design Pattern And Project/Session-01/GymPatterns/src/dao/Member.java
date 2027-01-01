
package dao;

public class Member {

    int id;
    String name;
    String city;
    int planMonths;
    double fee;

    public Member(int id, String name, String city, int planMonths, double fee) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.planMonths = planMonths;
        this.fee = fee;
    }

    public Member(String name, String city, int planMonths, double fee) {
        this.name = name;
        this.city = city;
        this.planMonths = planMonths;
        this.fee = fee;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getPlanMonths() {
        return planMonths;
    }

    public double getFee() {
        return fee;
    }
}
