/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trackobjects;

/**
 *
 * @author ihane
 */
public class Obstacle extends TrackObject {

    private static final double WIDTH = 40;
    private static final double HEIGHT = 40;
    private static final String IMAGE_NAME = "obstacle.png";

    public Obstacle(double x, double y) {
        super(x, y,WIDTH, HEIGHT, IMAGE_NAME);
    }

    @Override
    public void applyEffect(Vehicle v) {
        v.onCollision();
        deactivate();
    }
}


