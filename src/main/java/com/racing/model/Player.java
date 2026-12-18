/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author user
 */
package com.racing.model;
public class Player {

private String name;
private Vehicle vehicle;
private int lapsCompleted;
private int nextCheckpoint;
private double finishTime;
private boolean finished;

public Player(String name, Vehicle vehicle) {
    this.name = name;
    this.vehicle = vehicle;
    this.lapsCompleted = 0;
    this.nextCheckpoint = 0;
    this.finishTime = 0;
    this.finished = false;
}

public void reachCheckpoint(int order) {
    if (finished) {
        return;
    }
    if (order == nextCheckpoint) {
        nextCheckpoint = nextCheckpoint + 1;
        System.out.println(name + " passed checkpoint " + (order + 1));
    }
}

public boolean crossFinishLine(int checkpointCount, int totalLaps, double raceTime) {
    if (finished) {
        return false;
    }
    if (nextCheckpoint < checkpointCount) {
        System.out.println(name + " missed a checkpoint! Lap not counted.");
        return false;
    }

    lapsCompleted = lapsCompleted + 1;
    nextCheckpoint = 0;
    System.out.println(name + " finished lap " + lapsCompleted + " of " + totalLaps);

    if (lapsCompleted >= totalLaps) {
        finished = true;
        finishTime = raceTime;
        System.out.println(name + " finished the race in " + String.format("%.2f", raceTime) + " seconds!");
    }
    return true;
}

public int getCurrentLap(int totalLaps) {
    int lap = lapsCompleted + 1;
    if (lap > totalLaps) {
        lap = totalLaps;
    }
    return lap;
}

public void reset() {
    lapsCompleted = 0;
    nextCheckpoint = 0;
    finishTime = 0;
    finished = false;
    vehicle.resetState();
    System.out.println(name + " is ready for a new race.");
}

public String getName() {
    return name;
}

public Vehicle getVehicle() {
    return vehicle;
}

public int getLapsCompleted() {
    return lapsCompleted;
}

public int getNextCheckpoint() {
    return nextCheckpoint;
}

public boolean isFinished() {
    return finished;
}

public double getFinishTime() {
    return finishTime;
}
}