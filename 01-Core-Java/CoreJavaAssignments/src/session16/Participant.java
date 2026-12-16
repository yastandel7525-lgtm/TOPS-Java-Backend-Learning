package session16;

public class Participant {
    String participantId;
    String name;
    String college;
    String event;
    int fee;

    public Participant(String participantId, String name, String college, String event, int fee) {
        this.participantId = participantId;
        this.name = name;
        this.college = college;
        this.event = event;
        this.fee = fee;
    }

    public String toString() {
        return participantId + " " + name + " " + college + " " + event + " " + fee;
    }
}