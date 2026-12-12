package com.raman.aihelp.corejava.chapterone;

/*
 *  Concept 3.1.5
 *  Object identity, lifetime and reachability
 *Identity: Identifies a particular object independently of its current state.

 *Variable lifetime: A local variable belongs to a method's execution context.

 *Object lifetime: An object can survive the method that created it.

 *Object graph: Objects are vertices and references are directed edges.

 *GC roots: Starting references used by the JVM for reachability analysis.

 *Reachability: An object is strongly reachable when a strong reference path exists from a GC root.

 *Circular references: Cycles do not prevent collection when the entire cycle is unreachable.

 *Eligibility: Becoming unreachable does not guarantee immediate collection.

 *Memory leak: Objects that are no longer useful remain reachable and unnecessarily retain memory.

 *Mental model: Do not count references. Trace paths from GC roots.
 *
 * */
class Node {

    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }
}

public class CircularReferenceLab {

    public static void main(String[] args) {

        // TODO 1:
        // Create nodes a, b and c.
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);

        // TODO 2:
        // Construct the cycle:
        // A -> B -> C -> A

        a.next = b;
        b.next = c;
        c.next = a;
        // TODO 3:
        // Assign null to b and c.
        b = null;
        c = null;

        // TODO 4:
        // Print all three node values
        // using only reference a.

        System.out.println(a.val);
        System.out.println(a.next.val);
        System.out.println(a.next.next.val);
        // TODO 5:
        // Assign null to a.

        a = null;
        // TODO 6:
        // Explain how many nodes are
        // now eligible for collection.
        // all three are eligible for gc.
    }
}
