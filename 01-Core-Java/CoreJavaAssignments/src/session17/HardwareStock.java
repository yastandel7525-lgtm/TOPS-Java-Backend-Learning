package session17;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class HardwareStock {
    public static void main(String[] args) {

        LinkedHashMap<String, Item> stock = new LinkedHashMap<>();
        stock.put("HW-101", new Item("HW-101", "Hammer", 250, 15));
        stock.put("HW-102", new Item("HW-102", "Screwdriver", 120, 8));
        stock.put("HW-103", new Item("HW-103", "Wrench", 340, 0));
        stock.put("HW-104", new Item("HW-104", "DrillBit", 180, 6));
        stock.put("HW-105", new Item("HW-105", "Pliers", 210, 0));
        stock.put("HW-106", new Item("HW-106", "Tape", 150, 9));
        stock.put("HW-107", new Item("HW-107", "Saw", 420, 12));
        stock.put("HW-108", new Item("HW-108", "Brush", 90, 4));


        Item a = stock.get("HW-101");
        if (a != null) System.out.println(a);
        else System.out.println("Item not found");

        Item b = stock.get("HW-104");
        if (b != null) System.out.println(b);
        else System.out.println("Item not found");

        Item c = stock.get("HW-999");
        if (c != null) System.out.println(c);
        else System.out.println("Item not found");

        if (stock.containsKey("HW-102")) {
            stock.get("HW-102").quantity += 25;
        }

     
        for (Map.Entry<String, Item> e : stock.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue().name + " " + e.getValue().price + " " + e.getValue().quantity);
        }

    
        System.out.println("Size before: " + stock.size());
       
        System.out.println("Size after: " + stock.size());


        ArrayList<Item> restock = new ArrayList<>();
        for (Map.Entry<String, Item> e : stock.entrySet()) {
            if (e.getValue().quantity <= 10) {
                restock.add(e.getValue());
            }
        }

        Collections.sort(restock);

        System.out.println("Restock items:");
        for (Item item : restock) {
            System.out.println(item);
        }
    }
}