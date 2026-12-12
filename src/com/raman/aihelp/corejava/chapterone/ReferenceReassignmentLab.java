package com.raman.aihelp.corejava.chapterone;

/**
 * Concept 3.1.3 —  Object mutation vs reference reassignment
 * <p>
 * Object mutation changes an object's internal state without changing its identity.
 * <p>
 * Reference reassignment changes the reference value stored in a variable without necessarily modifying any object.
 * <p>
 * Aliased reference variables remain independent.
 * <p>
 * Mutations do not propagate between reference variables. Multiple aliases observe the same shared object.
 * <p>
 * Assigning null removes one reference, not necessarily the object.
 * <p>
 * A final reference prevents reassignment but does not automatically make the referenced object immutable.
 * <p>
 * Mental model: Inspect the left-hand side of every assignment to determine which storage location changes.
 *
 *
 */

public class ReferenceReassignmentLab {

    public static void main(String[] args) {

        Employee e1 = new Employee(100);
        Employee e2 = e1;
        Employee e3 = new Employee(200);

        // TODO 1:
        // Modify Employee A using e2.
        e2.id = 500;

        // TODO 2:
        // Reassign e2 to Employee B.

        e2 = e3;
        // TODO 3:
        // Modify Employee B using e2.
        e2.id = 700;

        // TODO 4:
        // Print all three IDs.
        System.out.println(e1.id);
        System.out.println(e2.id);
        System.out.println(e3.id);

    }
}
