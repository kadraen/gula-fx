/*
* File: LengthUnit.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

public enum LengthUnit {

    MM("mm", 0.001),
    CM("cm", 0.01),
    DM("dm", 0.1),
    M("m", 1);

    private final String symbol;
    private final double meters;

    LengthUnit(String symbol, double meters) {
        this.symbol = symbol;
        this.meters = meters;
    }

    public String symbol() {
        return symbol;
    }

    public String cubicSymbol() {
        return symbol + "³";
    }

    public double toMeters(double length) {
        return length * meters;
    }

    public double toCubicMeters(double volume) {
        return volume * meters * meters * meters;
    }

    public static LengthUnit fromSymbol(String symbol) {
        for (LengthUnit unit : values()) {
            if (unit.symbol.equals(symbol)) {
                return unit;
            }
        }
        throw new IllegalArgumentException("Ismeretlen mértékegység: " + symbol);
    }

    @Override
    public String toString() {
        return symbol;
    }

}
