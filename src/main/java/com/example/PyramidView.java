/*
* File: PyramidView.java
* Author: Kazi Máté Benjámin
* Copyright: 2026, Kazi Máté Benjámin
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/kadraen/
* Licenc: MIT
*/

package com.example;

import javafx.animation.AnimationTimer;
import javafx.application.ConditionalFeature;
import javafx.application.Platform;
import javafx.scene.AmbientLight;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.MeshView;
import javafx.scene.transform.Rotate;

public class PyramidView {

    private static final double MODEL_SIZE = 200;

    private static final double DEGREES_PER_SECOND = 30;

    private final MeshView meshView = new MeshView();
    private final Rotate spin = new Rotate(35, Rotate.Y_AXIS);
    private final Node node;
    private boolean dragging;
    private boolean spinning = true;
    private double lastX;

    public PyramidView(double width, double height) {
        if (!Platform.isSupported(ConditionalFeature.SCENE3D)) {
            node = new Label("a 3D nézet nem támogatott a masinádon");
            return;
        }

        PhongMaterial material = new PhongMaterial(Color.web("#cfa04a"));
        material.setSpecularColor(Color.web("#3a3328"));
        material.setSpecularPower(14);
        meshView.setMaterial(material);
        meshView.setVisible(false);

        Group model = new Group(meshView);
        model.getTransforms().addAll(new Rotate(20, Rotate.X_AXIS), spin);

        PointLight light = new PointLight(Color.gray(0.7));
        light.setTranslateX(-400);
        light.setTranslateY(-500);
        light.setTranslateZ(-600);

        PointLight fill = new PointLight(Color.gray(0.25));
        fill.setTranslateX(500);
        fill.setTranslateY(-200);
        fill.setTranslateZ(-400);

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-700);
        camera.setNearClip(1);
        camera.setFarClip(5000);

        SubScene subScene = new SubScene(new Group(model, light, fill, new AmbientLight(Color.gray(0.42))),
                width, height, true, SceneAntialiasing.BALANCED);
        subScene.setCamera(camera);
        subScene.setFill(Color.TRANSPARENT);
        subScene.setPickOnBounds(true);
        node = subScene;

        enableDragging();
        startSpinning();
    }

    public Node getNode() {
        return node;
    }

    public void show(Pyramid pyramid) {
        double scale = MODEL_SIZE / Math.max(pyramid.side() * Math.sqrt(2), pyramid.height());
        meshView.setMesh(PyramidMesh.create((float) (pyramid.side() * scale),
                (float) (pyramid.height() * scale)));
        meshView.setVisible(true);
    }

    public void clear() {
        meshView.setVisible(false);
    }

    public void setSpinning(boolean spinning) {
        this.spinning = spinning;
    }

    private void enableDragging() {
        node.setOnMousePressed(event -> {
            dragging = true;
            lastX = event.getSceneX();
        });
        node.setOnMouseDragged(event -> {
            spin.setAngle(spin.getAngle() - (event.getSceneX() - lastX) / 2);
            lastX = event.getSceneX();
        });
        node.setOnMouseReleased(event -> dragging = false);
    }

    private void startSpinning() {
        new AnimationTimer() {
            private long previous;

            @Override
            public void handle(long now) {
                if (previous != 0 && spinning && !dragging) {
                    spin.setAngle(spin.getAngle() + DEGREES_PER_SECOND * (now - previous) / 1e9);
                }
                previous = now;
            }
        }.start();
    }

}
