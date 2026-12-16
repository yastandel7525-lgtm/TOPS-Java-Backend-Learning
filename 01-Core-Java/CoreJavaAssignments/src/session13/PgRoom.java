package session13;

public class PgRoom {
    int roomNo;
    int capacity;
    int occupied;

    public PgRoom(int roomNo, int capacity, int occupied) {
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public void allotBed() {
        if (occupied == capacity) {
            throw new IllegalStateException("Room " + roomNo + " is full");
        }
        occupied++;
    }
}