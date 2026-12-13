package com.raman.aihelp.corejava.chaptertwo;

import java.util.HashMap;
import java.util.Map;

class FrequencyCounter {

    private final Map<Integer, Integer> frequencies =
            new HashMap<>();

    public void add(int number) {

        // TODO 1:
        // Retrieve the existing frequency safely.
        Integer count = frequencies.get(number);
        int value = count == null ? 0 : count;

        // TODO 2:
        // Calculate the new frequency.
        int newFrequency = value + 1;

        // TODO 3:
        // Update the map.
        frequencies.put(number, newFrequency);
    }

    public int getFrequency(int number) {

        // TODO 4:
        // Return zero if the number is absent.

        Integer count = frequencies.get(number);
        int value = count == null ? 0 : count;
        return value;
    }

    public void remove(int number) {

        // TODO 5:
        // Handle an absent number.
        Integer count = frequencies.get(number);
        int value = count == null ? 0 : count;
        if (value == 0) {
            return;
        }
        // TODO 6:
        // Decrement its frequency.
        value--;

        // TODO 7:
        // Remove the key if its frequency reaches zero.
        if (value == 0) {
            frequencies.remove(number);
        } else frequencies.put(number, value);
    }

    public static void main(String[] args) {
        FrequencyCounter counter = new FrequencyCounter();

        counter.add(10);
        counter.add(10);
        counter.add(20);

        System.out.println(counter.getFrequency(10)); // 2
        System.out.println(counter.getFrequency(20)); // 1
        System.out.println(counter.getFrequency(30)); // 0

        counter.remove(10);

        System.out.println(counter.getFrequency(10)); // 1

        counter.remove(10);

        System.out.println(counter.getFrequency(10)); // 0

        counter.remove(99); // No change
    }
}
