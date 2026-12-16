package session14;

public class InvalidAgeException extends Exception {
    int age;

    public InvalidAgeException(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}