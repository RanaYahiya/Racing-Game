/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;
import com.racing.model.Vehicle;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
/**
 *
 * @author samaosama
 */
public class MainApp extends Application{
 




    private static final String APP_TITLE = "Racing Game";
    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        setupStage();
        showSelection();
        stage.show();
    }

    private void setupStage() {
        stage.setTitle(APP_TITLE);
        stage.setResizable(false);
    }

    private void displayScene(Scene scene) {
        stage.setScene(scene);
    }

    public void showSelection() {
        SelectionScene selectionScene = new SelectionScene(this);
        displayScene(selectionScene.getScene());
    }

    public void startRace(Vehicle vehicle1, Vehicle vehicle2, int laps) {
        RaceScene raceScene = new RaceScene(this, vehicle1, vehicle2, laps);
        displayScene(raceScene.getScene());
        raceScene.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

