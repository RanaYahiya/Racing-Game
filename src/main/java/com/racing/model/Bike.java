package com.racing.model;

public class Bike extends Vehicle {

    private static final double MAX_SPEED = 350;
    private static final double ACCELERATION = 200;
    private static final double HANDLING = 210;
    private static final double SPEED_LOSS = 0.55;

    public Bike() {
        super("Bike", MAX_SPEED, ACCELERATION, HANDLING);
    }

    @Override
    public void onCollision() {
        loseSpeed(SPEED_LOSS);
    }

    @Override
    public String getSpecialEffect() {
        return "Hitting an obstacle costs more speed";
    }
}