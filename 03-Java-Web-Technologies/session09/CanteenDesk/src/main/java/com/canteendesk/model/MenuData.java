
package com.canteendesk.model;

import java.util.ArrayList;

public class MenuData {

    public static ArrayList<MenuItem> getAllItems() {

        ArrayList<MenuItem> items = new ArrayList<MenuItem>();

        items.add(new MenuItem(1, "Veg Sandwich", "Snacks", 40));
        items.add(new MenuItem(2, "Samosa", "Snacks", 20));
        items.add(new MenuItem(3, "Masala Dosa", "South Indian", 60));
        items.add(new MenuItem(4, "Idli", "South Indian", 30));
        items.add(new MenuItem(5, "Veg Burger", "Fast Food", 50));
        items.add(new MenuItem(6, "French Fries", "Fast Food", 80));
        items.add(new MenuItem(7, "Tea", "Drinks", 10));
        items.add(new MenuItem(8, "Cold Coffee", "Drinks", 70));

        return items;
    }

    // Find menu item by ID
    public static MenuItem findById(int id) {

        ArrayList<MenuItem> items = getAllItems();

        for (MenuItem item : items) {

            if (item.getItemId() == id) {
                return item;
            }
        }

        return null;
    }

    // Get menu items by category
    public static ArrayList<MenuItem> getByCategory(String category) {

        ArrayList<MenuItem> allItems = getAllItems();

        ArrayList<MenuItem> filteredItems = new ArrayList<MenuItem>();

        for (MenuItem item : allItems) {

            if (item.getCategory().equalsIgnoreCase(category)) {
                filteredItems.add(item);
            }
        }

        return filteredItems;
    }
}
