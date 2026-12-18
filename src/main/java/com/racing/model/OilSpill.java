/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;
/**
 *
 * @author ihane
 */
public class OilSpill extends TrackObject {

    private static final double WIDTH = 60;
    private static final double HEIGHT = 60;
    private static final double  DURATION = 0.6;
    private static final String IMAGE_NAME = "oil.png";

    public OilSpill(double x, double y) {
        super(x, y,WIDTH,HEIGHT, IMAGE_NAME);
    }

    @Override
    public void applyEffect(Vehicle v) {
        if (!v.isSkidding()) {
            v.loseControl(DURATION);
        }
    }
}
