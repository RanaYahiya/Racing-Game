package com.racing.model;

public abstract class Vehicle {

    private static final double DEFAULT_WIDTH = 60;
    private static final double DEFAULT_HEIGHT = 30;
    private static final double FRICTION = 220;
    private static final double BOOST_FACTOR = 1.6;
    private static final double BOOST_ACCELERATION_FACTOR = 3;
    private static final double BOOST_KICK = 0.3;
    private static final double OVERSPEED_DECAY = 440;
    private static final double MIN_TURN_SPEED = 5;
    private static final double FULL_TURN_SPEED_RATIO = 0.3;
    private static final double MIN_TURN_FACTOR = 0.3;
    private static final double TURN_SPEED_BONUS = 1;

    private String name;
    private double maxSpeed;
    private double acceleration;
    private double handling;

    private double x;
    private double y;
    private double oldX;
    private double oldY;
    private double width;
    private double height;
    private double speed;
    private double heading;
    private double boostTimeLeft;
    private double skidTimeLeft;

    public Vehicle(String name, double maxSpeed, double acceleration, double handling) {
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.speed = 0;
        this.heading = 0;
        this.boostTimeLeft = 0;
        this.skidTimeLeft = 0;
    }

    public abstract void onCollision();

    public abstract String getSpecialEffect();

    public void accelerate(double dt) {
        double accel = acceleration;
        if (isBoosting()) {
            accel = acceleration * BOOST_ACCELERATION_FACTOR;
        }
        if (speed < getCurrentMaxSpeed()) {
            speed = speed + accel * dt;
            if (speed > getCurrentMaxSpeed()) {
                speed = getCurrentMaxSpeed();
            }
        }
    }

    public void brake(double dt) {
        speed = speed - acceleration * 1.5 * dt;
        double reverseLimit = -maxSpeed / 2;
        if (speed < reverseLimit) {
            speed = reverseLimit;
        }
    }

    public void coast(double dt) {
        if (speed > 0) {
            speed = speed - FRICTION * dt;
            if (speed < 0) {
                speed = 0;
            }
        } else if (speed < 0) {
            speed = speed + FRICTION * dt;
            if (speed > 0) {
                speed = 0;
            }
        }
    }

    public void steer(int direction, double dt) {
        if (isSkidding()) {
            return;
        }
        if (Math.abs(speed) < MIN_TURN_SPEED) {
            return;
        }
        double speedRatio = Math.abs(speed) / maxSpeed;
        double turnFactor = speedRatio / FULL_TURN_SPEED_RATIO;
        if (turnFactor > 1) {
            turnFactor = 1;
        }
        if (turnFactor < MIN_TURN_FACTOR) {
            turnFactor = MIN_TURN_FACTOR;
        }
        double turn = handling * turnFactor * (1 + TURN_SPEED_BONUS * speedRatio) * dt;
        if (speed < 0) {
            turn = -turn;
        }
        setHeading(heading + direction * turn);
    }

    public double angleDifference(double targetHeading) {
        double diff = (targetHeading - heading) % 360;
        if (diff > 180) {
            diff = diff - 360;
        }
        if (diff < -180) {
            diff = diff + 360;
        }
        return diff;
    }

    public void steerToward(double targetHeading, double dt) {
        if (isSkidding()) {
            return;
        }
        double diff = angleDifference(targetHeading);
        double speedRatio = Math.abs(speed) / maxSpeed;
        double maxTurn = handling * (1 + TURN_SPEED_BONUS * speedRatio) * dt;
        if (Math.abs(diff) <= maxTurn) {
            setHeading(targetHeading);
        } else if (diff > 0) {
            setHeading(heading + maxTurn);
        } else {
            setHeading(heading - maxTurn);
        }
    }

    public void update(double dt) {
        oldX = x;
        oldY = y;

        if (boostTimeLeft > 0) {
            boostTimeLeft = boostTimeLeft - dt;
            if (boostTimeLeft < 0) {
                boostTimeLeft = 0;
            }
        }
        if (skidTimeLeft > 0) {
            skidTimeLeft = skidTimeLeft - dt;
            if (skidTimeLeft < 0) {
                skidTimeLeft = 0;
            }
        }

        if (speed > getCurrentMaxSpeed()) {
            speed = speed - OVERSPEED_DECAY * dt;
            if (speed < getCurrentMaxSpeed()) {
                speed = getCurrentMaxSpeed();
            }
        }

        double radians = Math.toRadians(heading);
        x = x + Math.cos(radians) * speed * dt;
        y = y + Math.sin(radians) * speed * dt;
    }

    public void revertToPreviousPosition() {
        x = oldX;
        y = oldY;
    }

    public void loseSpeed(double fraction) {
        if (fraction < 0) {
            fraction = 0;
        }
        if (fraction > 1) {
            fraction = 1;
        }
        speed = speed * (1 - fraction);
    }

    public void startBoost(double seconds) {
        boostTimeLeft = seconds;
        if (speed >= 0) {
            speed = speed + maxSpeed * BOOST_KICK;
            if (speed > getCurrentMaxSpeed()) {
                speed = getCurrentMaxSpeed();
            }
        }
    }

    public void loseControl(double seconds) {
        skidTimeLeft = seconds;
    }

    public boolean intersects(double otherX, double otherY, double otherWidth, double otherHeight) {
        double half = Math.min(width, height) / 2;
        double left = x - half;
        double top = y - half;
        double right = x + half;
        double bottom = y + half;
        return left < otherX + otherWidth
                && right > otherX
                && top < otherY + otherHeight
                && bottom > otherY;
    }

    public void resetState() {
        speed = 0;
        boostTimeLeft = 0;
        skidTimeLeft = 0;
    }

    public boolean isBoosting() {
        return boostTimeLeft > 0;
    }

    public boolean isSkidding() {
        return skidTimeLeft > 0;
    }

    public double getCurrentMaxSpeed() {
        if (isBoosting()) {
            return maxSpeed * BOOST_FACTOR;
        }
        return maxSpeed;
    }

    public String getImageName() {
        return name.toLowerCase().replace(" ", "") + ".png";
    }

    public String getName() {
        return name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getAcceleration() {
        return acceleration;
    }

    public double getHandling() {
        return handling;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getSpeed() {
        return speed;
    }

    public double getHeading() {
        return heading;
    }

    public void setPosition(double newX, double newY) {
        x = newX;
        y = newY;
        oldX = newX;
        oldY = newY;
    }

    public void setSpeed(double newSpeed) {
        double reverseLimit = -maxSpeed / 2;
        if (newSpeed < reverseLimit) {
            newSpeed = reverseLimit;
        }
        if (newSpeed > getCurrentMaxSpeed()) {
            newSpeed = getCurrentMaxSpeed();
        }
        speed = newSpeed;
    }

    public void setHeading(double newHeading) {
        newHeading = newHeading % 360;
        if (newHeading < 0) {
            newHeading = newHeading + 360;
        }
        heading = newHeading;
    }
}
