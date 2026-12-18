/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author user
 */

    package com.racing.model;

import java.util.ArrayList;
import java.util.List;

public class Track {

public static final double WIDTH = 1000;
public static final double HEIGHT = 700;

// the pink cat track picture (copy it to src/main/resources/images/track.png)
private static final String IMAGE_NAME = "track.png";

// checkered strip in the top straight
private static final double FINISH_X = 490;
private static final double FINISH_Y = 50;
private static final double FINISH_WIDTH = 20;
private static final double FINISH_HEIGHT = 135;

private static final double START_HEADING = 0;

private List<Checkpoint> checkpoints;
private List<TrackObject> objects;
private List<double[]> walls;
private double[] startX;
private double[] startY;

public Track() {
    checkpoints = new ArrayList<>();
    objects = new ArrayList<>();
    walls = new ArrayList<>();
    startX = new double[] {450, 390};
    startY = new double[] {100, 160};
    buildWalls();
    buildCheckpoints();
    buildObjects();
}

private void addWall(double x, double y, double width, double height) {
    walls.add(new double[] {x, y, width, height});
}

private void buildWalls() {
    addWall(0, 0, 1000, 50);     
    addWall(0, 650, 1000, 50);   
    addWall(0, 0, 50, 700);       
    addWall(950, 0, 50, 700);     
    addWall(185, 185, 630, 330); 
}

private void buildCheckpoints() {
    checkpoints.add(new Checkpoint(0, 815, 300, 135, 20)); 
    checkpoints.add(new Checkpoint(1, 490, 515, 20, 135));
    checkpoints.add(new Checkpoint(2, 50, 300, 135, 20)); 
    checkpoints.add(new Checkpoint(3, 300, 50, 20, 135)); 
}

private void buildObjects() {
    objects.add(new Obstacle(650, 100));
    objects.add(new Obstacle(860, 450));
    objects.add(new Obstacle(700, 570));
    objects.add(new Obstacle(300, 570));
    objects.add(new Obstacle(100, 380));

    objects.add(new Boost(600, 140));
    objects.add(new Boost(850, 350));
    objects.add(new Boost(400, 560));
    objects.add(new Boost(110, 250));

    objects.add(new OilSpill(760, 100));
    objects.add(new OilSpill(600, 540));
    objects.add(new OilSpill(110, 450));
}

public boolean hitsWall(Vehicle v) {
    for (double[] wall : walls) {
        if (v.intersects(wall[0], wall[1], wall[2], wall[3])) {
            return true;
        }
    }
    return false;
}

public boolean touchesFinishLine(Vehicle v) {
    return v.intersects(FINISH_X, FINISH_Y, FINISH_WIDTH, FINISH_HEIGHT);
}

public void resetObjects() {
    for (TrackObject obj : objects) {
        obj.reset();
    }
}

public String getImageName() {
    return IMAGE_NAME;
}

public List<Checkpoint> getCheckpoints() {
    return checkpoints;
}

public int getCheckpointCount() {
    return checkpoints.size();
}

public List<TrackObject> getObjects() {
    return objects;
}

public List<double[]> getWalls() {
    return walls;
}

public double getStartX(int playerIndex) {
    return startX[playerIndex];
}

public double getStartY(int playerIndex) {
    return startY[playerIndex];
}

public double getStartHeading() {
    return START_HEADING;
}

public double getFinishX() {
    return FINISH_X;
}

public double getFinishY() {
    return FINISH_Y;
}

public double getFinishWidth() {
    return FINISH_WIDTH;
}

public double getFinishHeight() {
    return FINISH_HEIGHT;
}
}

