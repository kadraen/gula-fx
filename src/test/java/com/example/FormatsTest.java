/*
* File: FormatsTest.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import java.text.DecimalFormatSymbols;
import java.util.Locale;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FormatsTest {

    @Test
    public void volumeHasTwoDecimals() {
        Assert.assertEquals(Formats.volume(12), "12,00");
        Assert.assertEquals(Formats.volume(25.0 / 3), "8,33");
    }

    @Test
    public void smallVolumeKeepsThreeSignificantDigits() {
        Assert.assertEquals(Formats.volume(1.0 / 3), "0,333");
        Assert.assertEquals(Formats.volume(0.1 * 0.1 * 0.1 / 3), "0,000333");
    }

    @Test
    public void largeVolumeIsGrouped() {
        char separator = DecimalFormatSymbols.getInstance(Locale.forLanguageTag("hu-HU")).getGroupingSeparator();
        Assert.assertEquals(Formats.volume(1234.5), "1" + separator + "234,50");
    }

    @Test
    public void numberDropsTrailingZeros() {
        Assert.assertEquals(Formats.number(2.5), "2,5");
        Assert.assertEquals(Formats.number(3), "3");
    }

}
