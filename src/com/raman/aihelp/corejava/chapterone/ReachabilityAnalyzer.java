package com.raman.aihelp.corejava.chapterone;

import java.util.*;

class HeapObject {

    String name;

    List<HeapObject> references =
            new ArrayList<>();

    HeapObject(String name) {
        this.name = name;
    }
}

public class ReachabilityAnalyzer {

    static List<HeapObject> findUnreachable(
            List<HeapObject> allObjects,
            List<HeapObject> roots) {

        // TODO 1:
        // Design the state needed to remember
        // discovered objects.
        Set<HeapObject> discovered = new HashSet<>();

        // TODO 2:
        // Traverse from every root.
        for (HeapObject root : roots)
            traverse(root, discovered);

        // TODO 3:
        // Identify objects that were not
        // discovered during traversal.
        List<HeapObject> ans = new ArrayList<>();
        for (HeapObject object : allObjects) {
            if (!discovered.contains(object)) {
                ans.add(object);
            }
        }

        return ans;
    }

    static void traverse(
            HeapObject object,
            Set<HeapObject> visited) {

        // TODO 4:
        // Handle already visited objects.
        if (visited.contains(object)) {
            return;
        }

        // TODO 5:
        // Maintain the traversal invariant.
        visited.add(object);

        // TODO 6:
        // Traverse outgoing references.
        for (HeapObject obj : object.references) {
            traverse(obj, visited);
        }

    }

    static void traverse2(
            HeapObject object,
            Set<HeapObject> visited) {
        //You can combine the membership check and insertion:
        //HashSet.add() returns false when the element is already present.
        if (!visited.add(object)) {
            return;
        }

        for (HeapObject next : object.references) {
            traverse(next, visited);
        }
    }

    public static void main(String[] args) {

        HeapObject a = new HeapObject("A");
        HeapObject b = new HeapObject("B");
        HeapObject c = new HeapObject("C");
        HeapObject d = new HeapObject("D");
        HeapObject e = new HeapObject("E");

        a.references.add(b);
        b.references.add(c);
        c.references.add(b);

        d.references.add(e);
        e.references.add(d);

        List<HeapObject> allObjects =
                Arrays.asList(a, b, c, d, e);

        List<HeapObject> roots =
                Arrays.asList(a);

        List<HeapObject> unreachable =
                findUnreachable(allObjects, roots);

        for (HeapObject object : unreachable) {
            System.out.println(object.name);
        }
    }
}

