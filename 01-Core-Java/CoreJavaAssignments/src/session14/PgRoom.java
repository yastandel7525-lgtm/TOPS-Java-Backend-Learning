package session14;

public class PgRoom {
    int roomNo;
    int capacity;
    int occupied;

    public PgRoom(int roomNo, int capacity, int occupied) {
        this.roomNo = roomNo;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public void allotBed() throws RoomFullException {
        if (occupied == capacity) {
            throw new RoomFullException(roomNo);
        }
        occupied++;
    }
}