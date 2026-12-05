/*
* File: PyramidMesh.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import javafx.scene.shape.TriangleMesh;

final class PyramidMesh {

    private PyramidMesh() {
    }

    static float[] points(float side, float height) {
        float half = side / 2;
        float top = -height / 2;
        float bottom = height / 2;
        return new float[] {
            0, top, 0,   
            -half, bottom, -half,
            half, bottom, -half,
            half, bottom, half,
            -half, bottom, half,
        };
    }

    static int[] faces() {
        return new int[] {
            0, 0, 1, 0, 2, 0,
            0, 0, 2, 0, 3, 0,
            0, 0, 3, 0, 4, 0,
            0, 0, 4, 0, 1, 0,
            1, 0, 3, 0, 2, 0,
            1, 0, 4, 0, 3, 0,
        };
    }

    static int[] smoothingGroups() {
        return new int[] {1, 2, 4, 8, 16, 16};
    }

    static TriangleMesh create(float side, float height) {
        TriangleMesh mesh = new TriangleMesh();
        mesh.getPoints().addAll(points(side, height));
        mesh.getTexCoords().addAll(0, 0);
        mesh.getFaces().addAll(faces());
        mesh.getFaceSmoothingGroups().addAll(smoothingGroups());
        return mesh;
    }

}
