/*
* File: Calculation.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

public record Calculation(Pyramid pyramid, LengthUnit unit) {

    public double volume() {
        return pyramid.volume();
    }

}
