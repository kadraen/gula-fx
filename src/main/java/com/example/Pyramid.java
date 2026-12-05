/*
* File: Pyramid.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

public record Pyramid(double side, double height) {

    public Pyramid {
        if (!isPositiveFinite(side) || !isPositiveFinite(height)) {
            throw new IllegalArgumentException("az oldal és a magasság pozitív véges szám kell legyen.");
        }
    }

    private static boolean isPositiveFinite(double value) {
        return value > 0 && Double.isFinite(value);
    }

    public double volume() {
        return side * side * height / 3;
    }

}
