package com.racing.model;

public class SportsCar extends Vehicle {

    private static final double MAX_SPEED = 220;
    private static final double ACCELERATION = 110;
    private static final double HANDLING = 150;
    private static final double SPEED_LOSS = 0.35;
    private static final double CONTROL_LOSS_SECONDS = 0.7;

    public SportsCar() {
        super("Sports Car", MAX_SPEED, ACCELERATION, HANDLING);
    }

    @Override
    public void onCollision() {
        loseSpeed(SPEED_LOSS);
        loseControl(CONTROL_LOSS_SECONDS);
    }

    @Override
    public String getSpecialEffect() {
        return "Loses more control after hitting an obstacle";
    }
}
