package com.raman.aihelp.corejava.chapterone;

/**
 * Concept 3.1.1 — Objects, References and Identity
 * <p>
 * Class: Defines structure and behavior.
 * Object: An instance with its own identity and state.
 * Reference: A value identifying an object or representing null.
 * Declaration: does not create an object.
 * Object Creation: A successful new expression creates an instance and produces its reference.
 * Identity: Whether two references identify the same actual object.
 * State: Information contained in object fields.
 * Critical Distinction: Identical field values do not imply identical identity.
 * Memory Model: Local reference variables conceptually belong to method frames;
 * objects belong to the heap. Actual JVM optimizations may change physical representation.
 * Reference : A Java reference is a value through which an object can be accessed. It is not necessarily a raw memory address.
 * Its internal representation is managed by the JVM. Even if a garbage collector relocates an object, the JVM preserves the object's identity and ensures that existing references continue to refer to that same object.
 */
public class EmployeeMemoryLab {

    public static void main(String[] args) {

        // 1. Create an Employee with ID 101.
        Employee e1 = new Employee(101);

        // 2. Create a distinct Employee with the same ID.
        Employee e2 = new Employee(101);

        // TODO 3: Make e3 refer to one of the existing Employee objects.
        Employee e3;

        // 4. Print the ID of each object.
        System.out.println(e1.id);
        System.out.println(e2.id);
    }
}
