package com.raman.aihelp.corejava.chaptertwo;


class Inventory {

    private int quantity;

    Inventory(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void updateQuantity(Integer newQuantity) {

        // TODO 1:
        // Handle a missing quantity.
        if (newQuantity == null) {
            return;
        }

        // TODO 2:
        // Extract the primitive value safely.
        int value = newQuantity.intValue();

        // TODO 3:
        // Validate the supplied quantity.
        if (value < 0) {
            throw new IllegalArgumentException("Quantity Cannot be negative");
        }

        // TODO 4:
        // Update the current inventory state.
        this.quantity = value;
    }
}

public class InventoryUpdateLab {

    public static void main(String[] args) {

        Inventory inventory = new Inventory(100);

        inventory.updateQuantity(null);

        System.out.println(inventory.getQuantity());

        inventory.updateQuantity(Integer.valueOf(0));

        System.out.println(inventory.getQuantity());

        inventory.updateQuantity(Integer.valueOf(50));

        System.out.println(inventory.getQuantity());
        Integer number = Integer.valueOf(257);

        byte value = number.byteValue();

        System.out.println(value);
        System.out.println(number);
    }
}

