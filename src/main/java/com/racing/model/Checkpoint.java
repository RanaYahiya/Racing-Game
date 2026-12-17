/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.trackobjects;

/**
 *
 * @author ihane
 */
public class Checkpoint extends TrackObject {

    private final int order;

    public Checkpoint(int order, double x, double y, double width, double height) {
        super(x, y, width, height, null);
        this.order = order;
    }

    @Override
    public void applyEffect(Vehicle v) {
        
    }

    public int getOrder() {
        return order;
    }
}

