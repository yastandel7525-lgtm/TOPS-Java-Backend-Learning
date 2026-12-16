package session17;

public class Item implements Comparable<Item> {
    String itemCode;
    String name;
    double price;
    int quantity;

    public Item(String itemCode, String name, double price, int quantity) {
        this.itemCode = itemCode;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int compareTo(Item other) {
        return Double.compare(this.price, other.price);
    }

    public String toString() {
        return itemCode + " " + name + " " + price + " " + quantity;
    }
}