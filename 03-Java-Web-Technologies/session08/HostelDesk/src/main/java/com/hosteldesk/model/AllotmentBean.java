
package com.hosteldesk.model;

public class AllotmentBean {

    private String studentName;
    private String roomNo;
    private int months;

    // No-argument constructor
    public AllotmentBean() {

    }

    // Getter and Setter for studentName
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // Getter and Setter for roomNo
    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    // Getter and Setter for months
    public int getMonths() {
        return months;
    }

    public void setMonths(int months) {
        this.months = months;
    }

    // Calculate total rent
    public int getTotalRent() {
        return months * 4500;
    }
}
