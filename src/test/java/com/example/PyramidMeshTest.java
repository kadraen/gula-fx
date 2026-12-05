/*
* File: PyramidMeshTest.java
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

public class PyramidMeshTest {

    private static final float SIDE = 4;
    private static final float HEIGHT = 6;

    @Test
    public void apexIsAboveBaseCenter() {
        float[] p = PyramidMesh.points(SIDE, HEIGHT);
        Assert.assertEquals(p.length, 5 * 3);
        Assert.assertEquals(p[0], 0f);
        Assert.assertEquals(p[1], -HEIGHT / 2);
        Assert.assertEquals(p[2], 0f);
    }

    @Test
    public void baseIsSquareWithGivenSide() {
        float[] p = PyramidMesh.points(SIDE, HEIGHT);
        for (int i = 1; i <= 4; i++) {
            Assert.assertEquals(Math.abs(p[i * 3]), SIDE / 2);
            Assert.assertEquals(p[i * 3 + 1], HEIGHT / 2);
            Assert.assertEquals(Math.abs(p[i * 3 + 2]), SIDE / 2);
        }
    }

    @Test
    public void sixTrianglesWithValidIndices() {
        int[] f = PyramidMesh.faces();
        Assert.assertEquals(f.length, 6 * 6);
        Assert.assertEquals(PyramidMesh.smoothingGroups().length, 6);
        for (int i = 0; i < f.length; i += 2) {
            Assert.assertTrue(f[i] >= 0 && f[i] <= 4, "csúcspont-index: " + f[i]);
            Assert.assertEquals(f[i + 1], 0, "textúraindex");
        }
    }

    @Test
    public void allFacesPointOutwards() {
        float[] p = PyramidMesh.points(SIDE, HEIGHT);
        int[] f = PyramidMesh.faces();
        double[] centroid = {0, HEIGHT / 4.0, 0};
        for (int i = 0; i < f.length; i += 6) {
            double[] a = point(p, f[i]);
            double[] b = point(p, f[i + 2]);
            double[] c = point(p, f[i + 4]);
            double[] normal = cross(minus(b, a), minus(c, a));
            double[] faceCenter = {(a[0] + b[0] + c[0]) / 3, (a[1] + b[1] + c[1]) / 3, (a[2] + b[2] + c[2]) / 3};
            Assert.assertTrue(dot(normal, minus(faceCenter, centroid)) > 0, "befelé néz a(z) " + (i / 6) + ". lap");
        }
    }

    private static double[] point(float[] p, int index) {
        return new double[] {p[index * 3], p[index * 3 + 1], p[index * 3 + 2]};
    }

    private static double[] minus(double[] u, double[] v) {
        return new double[] {u[0] - v[0], u[1] - v[1], u[2] - v[2]};
    }

    private static double[] cross(double[] u, double[] v) {
        return new double[] {u[1] * v[2] - u[2] * v[1], u[2] * v[0] - u[0] * v[2], u[0] * v[1] - u[1] * v[0]};
    }

    private static double dot(double[] u, double[] v) {
        return u[0] * v[0] + u[1] * v[1] + u[2] * v[2];
    }

}
