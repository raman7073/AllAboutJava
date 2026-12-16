package com.raman.aihelp.corejava.chapterthree;


public final class RectangleDimension {

    private final int width;
    private final int height;

    public RectangleDimension(int width, int height) {
        // TODO 1: Initialize fields
        this.width = width;
        this.height = height;
    }

    @Override
    public boolean equals(Object obj) {

        // TODO 2: Handle same object identity
        if (this == obj) {
            return true;
        }

        // TODO 3: Reject incompatible types and null
        if(!(obj instanceof RectangleDimension)){
            return false;
        }
        // TODO 4: Safely cast the argument
        RectangleDimension r = (RectangleDimension) obj;
        // TODO 5: Compare relevant fields
        return this.height == r.height
                && this.width == r.width;
    }

    // hashCode() will be implemented in Lesson 3.4
    static void main(String[] args) {
        RectangleDimension r1 = new RectangleDimension(10,20);
        RectangleDimension r2 = new RectangleDimension(20,10);
        r1.equals(r2);
    }
}

