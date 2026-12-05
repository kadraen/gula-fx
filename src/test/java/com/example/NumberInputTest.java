/*
* File: NumberInputTest.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NumberInputTest {

    @DataProvider
    public Object[][] validInputs() {
        return new Object[][] {
            {"3", 3.0},
            {"2.5", 2.5},
            {"2,5", 2.5},
            {" 3 ", 3.0},
            {"00012", 12.0},
        };
    }

    @Test(dataProvider = "validInputs")
    public void acceptsPositiveNumbers(String text, double expected) {
        Assert.assertEquals(NumberInput.parsePositive(text).getAsDouble(), expected, 1e-9);
    }

    @DataProvider
    public Object[][] invalidInputs() {
        return new Object[][] {
            {""}, {"   "}, {null}, {"0"}, {"0,0"}, {"-3"}, {"."}, {"1.2.3"},
            {"3 cm"}, {"1e3"}, {"NaN"}, {"Infinity"}, {"2,"}, {",5"},
            {"1" + "0".repeat(400)},
        };
    }

    @Test(dataProvider = "invalidInputs")
    public void rejectsEverythingElse(String text) {
        Assert.assertTrue(NumberInput.parsePositive(text).isEmpty(), "elfogadta: " + text);
    }

}
