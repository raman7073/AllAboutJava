package com.raman.aihelp.corejava.chaptertwo;

/*
Concept 3.2.2-Wrapper classes — essential mental model

A primitive variable contains a primitive value.

A wrapper variable contains a reference to an immutable object representing a primitive value.

Ordinary Java generics require reference types, which is why collections use Integer rather than int.

Assigning a wrapper reference copies the reference, not the object.

Reassigning a wrapper variable does not mutate its previous object.

valueOf() returns a wrapper and may reuse an existing instance.

intValue() extracts a primitive int.

parseInt() converts text into a primitive int.

Wrappers can represent missing information through null.

Primitive arrays generally avoid wrapper-related memory overhead.

Fundamental rule: Immutability restricts object state changes; finality of a reference restricts variable reassignment.
 */
// TODO 1:
// Prevent subclassing of this class.
final class ImmutableInt {

    // TODO 2:
    // Declare a private field that cannot
    // be reassigned after initialization.
    private final int value;

    ImmutableInt(int value) {

        // TODO 3:
        // Initialize the field.
        this.value = value;

    }

    public int intValue() {

        // TODO 4:
        // Return the represented value.

        return this.value;
    }

    public ImmutableInt add(int amount) {

        // TODO 5:
        // Return a new ImmutableInt representing
        // the sum without modifying this object.
        int result = this.value + amount;
        return new ImmutableInt(result);
    }
}

public class ImmutableWrapperLab {

    public static void main(String[] args) {

        ImmutableInt a = new ImmutableInt(10);

        ImmutableInt b = a;

        ImmutableInt c = a.add(20);

        System.out.println(a.intValue());
        System.out.println(b.intValue());
        System.out.println(c.intValue());
    }
}

