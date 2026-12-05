/*
* File: LengthUnitTest.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LengthUnitTest {

    @Test
    public void cubicSymbol() {
        Assert.assertEquals(LengthUnit.CM.cubicSymbol(), "cm³");
    }

    @Test
    public void fromSymbolFindsUnit() {
        Assert.assertEquals(LengthUnit.fromSymbol("dm"), LengthUnit.DM);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void unknownSymbolIsRejected() {
        LengthUnit.fromSymbol("inch");
    }

    @Test
    public void conversionToMeters() {
        Assert.assertEquals(LengthUnit.CM.toMeters(300), 3.0, 1e-9);
        Assert.assertEquals(LengthUnit.DM.toCubicMeters(1000), 1.0, 1e-9);
    }

}
