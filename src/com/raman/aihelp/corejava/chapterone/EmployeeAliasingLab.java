package com.raman.aihelp.corejava.chapterone;
/*
 *Concept 3.1.2 — Reference Assignment and Aliasing
 *Assignment Principle: Java copies values during assignment.
 *Reference assignment: Copies the reference value, not the referenced object.
 *Aliasing: Multiple references provide access to the same object.
 *Object Creation: Reference assignment does not create a new object.
 *Shared State: Mutating a shared object through one references changes the state observed through its aliases.
 *Independent variables: Aliased reference variables remain independent variables,
 *even though they refer to the same object.
 *Backend implication: Assigning a mutable object to another variable does not create an independent snapshot.
 *JVM internals: Reference assignment between local variables typically involves loading and storing a reference value.
 *
 * */

public class EmployeeAliasingLab {

    public static void main(String[] args) {

        // TODO 1:
        // Create Employee A and assign it to e1.
        Employee e1 = new Employee(10);

        // TODO 2:
        // Declare e2 as an alias of Employee A.
        Employee e2 = e1;

        // TODO 3:
        // Create Employee B and assign it to e3.
        Employee e3 = new Employee(11);

        // TODO 4:
        // Declare e4 as another alias of Employee A.
        // Do not use e1 directly for this assignment.

        Employee e4 = e1;
        // TODO 5:
        // Modify Employee A through e4.
        e4.id = 90;

        // TODO 6:
        // Modify Employee B through e3.
        e3.id = 100;

        // TODO 7:
        // Print all four employee IDs.
        System.out.println(e1.id);
        System.out.println(e2.id);
        System.out.println(e3.id);
        System.out.println(e4.id);
    }
}

