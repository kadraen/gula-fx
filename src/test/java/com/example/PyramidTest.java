/*
* File: PyramidTest.java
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

public class PyramidTest {

    private static final double DELTA = 1e-9;

    @Test
    public void volumeOfSideThreeHeightFour() {
        Assert.assertEquals(new Pyramid(3, 4).volume(), 12.0, DELTA);
    }

    @Test
    public void volumeWithDecimalSide() {
        Assert.assertEquals(new Pyramid(2.5, 4).volume(), 25.0 / 3, DELTA);
    }

    @Test
    public void volumeIsNotZeroForSmallPyramid() {
        Assert.assertEquals(new Pyramid(1, 1).volume(), 1.0 / 3, DELTA);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void zeroSideIsRejected() {
        new Pyramid(0, 4);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void negativeHeightIsRejected() {
        new Pyramid(3, -1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void nanIsRejected() {
        new Pyramid(Double.NaN, 4);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void infinityIsRejected() {
        new Pyramid(3, Double.POSITIVE_INFINITY);
    }

}
