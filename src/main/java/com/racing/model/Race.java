/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author samaosama
 */
public class Race {

    public static final int COUNTDOWN = 0;
    public static final int RACING = 1;
    public static final int FINISHED = 2;

    private enum Phase {
        COUNTDOWN, RACING, FINISHED
    }

    private static final double START_COUNTDOWN_SECONDS = 3.0;
    private static final double GO_MESSAGE_SECONDS = 1.0;
    private static final double MAX_DT = 0.05;
    private static final double WALL_SPEED_KEEP_RATIO = 0.6;

    private final Track track;
    private final Player[] racers;
    private final int totalLaps;

    private final boolean[] upInput;
    private final boolean[] downInput;
    private final boolean[] leftInput;
    private final boolean[] rightInput;

    private Phase phase;
    private double countdownRemaining;
    private double raceElapsed;
    private Player winner;

    public Race(Track track, Player player1, Player player2, int totalLaps) {
        this.track = track;
        this.racers = new Player[]{player1, player2};
        this.totalLaps = totalLaps;

        int playersCount = racers.length;
        this.upInput = new boolean[playersCount];
        this.downInput = new boolean[playersCount];
        this.leftInput = new boolean[playersCount];
        this.rightInput = new boolean[playersCount];

        restart();
    }

    public void restart() {
        track.resetObjects();

        for (int i = 0; i < racers.length; i++) {
            racers[i].reset();

            Vehicle car = racers[i].getVehicle();
            car.setPosition(track.getStartX(i), track.getStartY(i));
            car.setHeading(track.getStartHeading());

            resetPlayerKeys(i);
        }

        raceElapsed = 0.0;
        countdownRemaining = START_COUNTDOWN_SECONDS;
        winner = null;
        phase = Phase.COUNTDOWN;
    }

    private void resetPlayerKeys(int playerIndex) {
        upInput[playerIndex] = false;
        downInput[playerIndex] = false;
        leftInput[playerIndex] = false;
        rightInput[playerIndex] = false;
    }

    public void setInput(int playerIndex, boolean up, boolean down, boolean left, boolean right) {
        upInput[playerIndex] = up;
        downInput[playerIndex] = down;
        leftInput[playerIndex] = left;
        rightInput[playerIndex] = right;
    }

    public void update(double dt) {
        double clampedDt = Math.min(dt, MAX_DT);

        switch (phase) {
            case COUNTDOWN:
                handleCountdownStep(clampedDt);
                break;
            case RACING:
                handleRacingStep(clampedDt);
                break;
            case FINISHED:
                break;
        }
    }

    private void handleCountdownStep(double dt) {
        countdownRemaining -= dt;
        if (countdownRemaining <= 0.0) {
            countdownRemaining = 0.0;
            phase = Phase.RACING;
        }
    }

    private void handleRacingStep(double dt) {
        raceElapsed += dt;

        for (int i = 0; i < racers.length; i++) {
            updateRacer(i, dt);
            if (winner != null) {
                phase = Phase.FINISHED;
                return;
            }
        }
    }

    private void updateRacer(int index, double dt) {
        Player player = racers[index];
        Vehicle vehicle = player.getVehicle();

        applyControls(index, vehicle, dt);
        vehicle.update(dt);

        handleCollisions(vehicle, upInput[index], dt);
        handleLapsAndFinish(player, vehicle);
    }

    private void applyControls(int index, Vehicle vehicle, double dt) {
        if (upInput[index]) {
            vehicle.accelerate(dt);
        } else if (downInput[index]) {
            vehicle.brake(dt);
        } else {
            vehicle.coast(dt);
        }

        int steerDir = 0;
        if (leftInput[index]) {
            steerDir--;
        }
        if (rightInput[index]) {
            steerDir++;
        }

        if (steerDir != 0) {
            vehicle.steer(steerDir, dt);
        }
    }

    private static final double WALL_SLIDE_SPEED_LOSS = 0.03;
    private static final double WALL_STOP_SPEED_LOSS = 0.12;
    private static final double WALL_SLIDE_MAX_ANGLE = 45;

    private void touchWall(Vehicle vehicle, double wallDirection, boolean gas, double dt) {
        boolean slightTouch = Math.abs(vehicle.angleDifference(wallDirection)) < WALL_SLIDE_MAX_ANGLE;
        if (gas && slightTouch) {
            vehicle.loseSpeed(WALL_SLIDE_SPEED_LOSS);
            vehicle.steerToward(wallDirection, dt * 0.5);
        } else {
            vehicle.loseSpeed(WALL_STOP_SPEED_LOSS);
        }
    }

    private void handleCollisions(Vehicle vehicle, boolean gas, double dt) {
        if (track.hitsWall(vehicle)) {
            double newX = vehicle.getX();
            double newY = vehicle.getY();
            vehicle.revertToPreviousPosition();
            double oldX = vehicle.getX();
            double oldY = vehicle.getY();

            vehicle.setPosition(newX, oldY);
            if (!track.hitsWall(vehicle)) {
                touchWall(vehicle, Math.cos(Math.toRadians(vehicle.getHeading())) >= 0 ? 0 : 180, gas, dt);
            } else {
                vehicle.setPosition(oldX, newY);
                if (!track.hitsWall(vehicle)) {
                    touchWall(vehicle, Math.sin(Math.toRadians(vehicle.getHeading())) >= 0 ? 90 : 270, gas, dt);
                } else {
                    vehicle.setPosition(oldX, oldY);
                    vehicle.loseSpeed(WALL_SPEED_KEEP_RATIO);
                }
            }
        }

        for (TrackObject obj : track.getObjects()) {
            if (obj.isTouching(vehicle)) {
                obj.applyEffect(vehicle);
            }
        }
    }

    private void handleLapsAndFinish(Player player, Vehicle vehicle) {
        for (Checkpoint cp : track.getCheckpoints()) {
            if (cp.isTouching(vehicle)) {
                player.reachCheckpoint(cp.getOrder());
            }
        }

        if (track.touchesFinishLine(vehicle)) {
            boolean completedLap = player.crossFinishLine(
                    track.getCheckpointCount(), totalLaps, raceElapsed);
            if (completedLap && player.isFinished() && winner == null) {
                winner = player;
            }
        }
    }

    public int getCountdownNumber() {
        return (int) Math.ceil(countdownRemaining);
    }

    public boolean showGo() {
        return phase == Phase.RACING && raceElapsed < GO_MESSAGE_SECONDS;
    }

    public boolean isCountdown() {
        return phase == Phase.COUNTDOWN;
    }

    public boolean isRacing() {
        return phase == Phase.RACING;
    }

    public boolean isFinished() {
        return phase == Phase.FINISHED;
    }

    public int getState() {
        switch (phase) {
            case COUNTDOWN:
                return COUNTDOWN;
            case RACING:
                return RACING;
            default:
                return FINISHED;
        }
    }

    public Track getTrack() {
        return track;
    }

    public Player getPlayer(int index) {
        return racers[index];
    }

    public int getTotalLaps() {
        return totalLaps;
    }

    public double getRaceTime() {
        return raceElapsed;
    }

    public Player getWinner() {
        return winner;
    }
}