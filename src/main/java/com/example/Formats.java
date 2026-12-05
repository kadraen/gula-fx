/*
* File: Formats.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import java.text.NumberFormat;
import java.util.Locale;

public final class Formats {

    private static final Locale HUNGARIAN = Locale.forLanguageTag("hu-HU"); // magyar formátum

    private Formats() {
    }

    public static String number(double value) {
        NumberFormat format = NumberFormat.getNumberInstance(HUNGARIAN);
        format.setMaximumFractionDigits(6);
        return format.format(value);
    }

    // formázás
    public static String volume(double value) {
        int decimals = 2;
        if (value > 0 && value < 1) {
            decimals = Math.max(2, 2 - (int) Math.floor(Math.log10(value)));
        }
        NumberFormat format = NumberFormat.getNumberInstance(HUNGARIAN);
        format.setMinimumFractionDigits(decimals);
        format.setMaximumFractionDigits(decimals);
        return format.format(value);
    } 

}
