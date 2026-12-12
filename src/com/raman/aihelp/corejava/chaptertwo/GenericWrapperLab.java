package com.raman.aihelp.corejava.chaptertwo;


class Box<T> {

    // TODO 1:
    // Declare the value field.
    private T value;


    public void set(T value) {

        // TODO 2:
        // Store the supplied value.
        this.value = value;

    }

    public T get() {

        // TODO 3:
        // Return the stored value.

        return this.value;
    }
}

public class GenericWrapperLab {

    public static void main(String[] args) {

        Box<Integer> numberBox = new Box<>();

        int number = 100;

        // TODO 4:
        // Explicitly convert the primitive
        // into an Integer and store it.
        Integer val = Integer.valueOf(number);
        numberBox.set(val);

        // TODO 5:
        // Retrieve the Integer and explicitly
        // extract its primitive value.
        Integer v = numberBox.get();
        int value = v.intValue();
        // TODO 6:
        // Print the extracted primitive value.
        System.out.println(value);

        Box<String> textBox = new Box<>();

        // TODO 7:
        // Store and print "Java".
        textBox.set("Java");
        System.out.println(textBox.get());

    }
}

