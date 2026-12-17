/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trackobjects;

/**
 *
 * @author ihane
 */
public class Boost extends TrackObject {

    private static final double WIDTH = 60;
    private static final double HEIGHT = 40;
    private static final String IMAGE_NAME = "boost.png";
    private static final double DURATION = 2.0;

    public Boost(double x, double y, double width, double height) {
        super(x, y, width, height, IMAGE_NAME);
    }

    public Boost(double x, double y) {
        this(x, y, WIDTH, HEIGHT);
    }

    @Override
    public void applyEffect(Vehicle v) {
        v.startBoost(DURATION);
    }
}
