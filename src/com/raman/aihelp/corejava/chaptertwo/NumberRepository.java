package com.raman.aihelp.corejava.chaptertwo;

import java.util.ArrayList;
import java.util.List;

class NumberRepository {

    private final List<Integer> numbers =
            new ArrayList<>();

    public void add(int number) {

        // TODO 1
        numbers.add(number);
    }

    public boolean removeValue(int number) {

        // TODO 2:
        // Remove the first occurrence of the value,
        // not the element at that index.
        return numbers.remove(Integer.valueOf(number));

    }

    public int removeAt(int index) {

        // TODO 3:
        // Remove by position and return the value.
        return numbers.remove(index);
    }

    public void print() {
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        NumberRepository repository = new NumberRepository();

        repository.add(10);
        repository.add(20);
        repository.add(30);
        repository.add(20);

        repository.print();
        // [10, 20, 30, 20]


        System.out.println(repository.removeValue(20));
        // true

        repository.print();
        // [10, 30, 20]


        System.out.println(repository.removeAt(10));
        // 30

        repository.print();
        // [10, 20]

        System.out.println(repository.removeValue(99));
        // false
    }
}