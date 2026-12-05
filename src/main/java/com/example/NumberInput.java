/*
* File: NumberInput.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import java.util.OptionalDouble;
import java.util.regex.Pattern;

public final class NumberInput {

    private static final Pattern NUMBER = Pattern.compile("[0-9]+([.,][0-9]+)?");

    private NumberInput() {
    }

    public static OptionalDouble parsePositive(String text) {
        if (text == null) {
            return OptionalDouble.empty();
        }
        String trimmed = text.trim();
        if (!NUMBER.matcher(trimmed).matches()) {
            return OptionalDouble.empty();
        }
        double value = Double.parseDouble(trimmed.replace(',', '.'));
        return value > 0 && Double.isFinite(value) ? OptionalDouble.of(value) : OptionalDouble.empty();
    }

}
