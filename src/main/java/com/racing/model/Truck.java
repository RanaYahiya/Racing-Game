package com.racing.model;

public class Truck extends Vehicle {

    private static final double MAX_SPEED = 280;
    private static final double ACCELERATION = 150;
    private static final double HANDLING = 110;
    private static final double SPEED_LOSS = 0.10;

    public Truck() {
        super("Truck", MAX_SPEED, ACCELERATION, HANDLING);
    }

    @Override
    public void onCollision() {
        loseSpeed(SPEED_LOSS);
    }

    @Override
    public String getSpecialEffect() {
        return "Obstacles slow it down much less";
    }
}