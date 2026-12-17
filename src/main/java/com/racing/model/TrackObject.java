/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trackobjects;

/**
 *
 * @author ihane
 */

public abstract class TrackObject {

    private final double x;
    private final double y;
    private final double width;
    private final double height;
    private boolean active = true;
    private String imageName;

    public TrackObject(double x, double y, double width, double height, String imageName) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.imageName = imageName;
    }

    public boolean isTouching(Vehicle v) {
        if (!active) {
            return false;
        }

        return v.intersects(x, y, width, height);
    }

    public abstract void applyEffect(Vehicle v);

    public String getImageName() {
        return imageName;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }

    public boolean isActive() { return active; }

    public void deactivate() {
        active = false;
    }

    public void reset() {
        active = true;
    }
}




