package com.raman.aihelp.corejava.chapterfour;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductKeyTest {
    private final ProductKey key = new ProductKey(1, 101);

    @Test
    void sameIdsAreEqual() {
        assertEquals(new ProductKey(1, 101), key);
    }

    @Test
    void differentSellersAreUnequal() {
        assertNotEquals(new ProductKey(2, 101), key);
    }

    @Test
    void differentProductsAreUnequal() {
        assertNotEquals(new ProductKey(1, 102), key);
    }

    @Test
    void keyIsUnequalToNull() {
        assertNotNull(key);
    }

    @Test
    void keyIsUnequalToString() {
        assertNotEquals("101", key);
    }

    @Test
    void keyEqualsItself() {
        assertEquals(key, key);
    }

    @Test
    void separatelyCreatedKeysAreDistinctObjects() {
        assertNotSame(new ProductKey(1, 101), key);
    }

    @Test
    void assignmentPreservesIdentity() {
        assertSame(key, key);
    }

    @Test
    void equalKeysHaveEqualHashCodes() {
        ProductKey other = new ProductKey(1, 101);
        assertEquals(key.hashCode(), other.hashCode());
    }

    static void main(String[] args) {
        ProductKey a = new ProductKey(1L, 101L);
        ProductKey b = new ProductKey(1L, 101L);
        ProductKey c = new ProductKey(2L, 101L);
        ProductKey d = new ProductKey(1L, 102L);
        ProductKey e = a;

        // Logical equality
        assert a.equals(b);
        assert b.equals(a);

        // Different business identities
        assert !a.equals(c);
        assert !a.equals(d);

        // Reflexivity and aliasing
        assert a.equals(a);
        assert a.equals(e);

        // Null and incompatible types
        assert !a.equals(null);
        assert !a.equals("101");

        // Equal-object hash guarantee
        assert a.hashCode() == b.hashCode();
        assert a.hashCode() == e.hashCode();

        // Consistency
        int before = a.hashCode();
        int after = a.hashCode();

        assert before == after;

        // Transitivity
        ProductKey f = new ProductKey(1L, 101L);

        assert a.equals(b);
        assert b.equals(f);
        assert a.equals(f);

        // Large long values
        ProductKey p = new ProductKey(
                4294967297L, 101L);

        ProductKey q = new ProductKey(
                4294967297L, 101L);

        assert p.equals(q);
        assert p.hashCode() == q.hashCode();

        System.out.println("All tests passed.");

    }
}
