/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class WinnerPopup {

    private VBox panel;
    private Label heading;
    private Label winner;
    private Label raceTime;
    private Button restart;
    private Button backToMenu;

    public WinnerPopup() {

        panel = new VBox(20);
        panel.setAlignment(Pos.CENTER);

        Insets space = new Insets(30);
        panel.setPadding(space);

        heading = new Label("RACE WINNER");
        winner = new Label();
        raceTime = new Label();

        restart = new Button("Restart Race");
        backToMenu = new Button("Back to Menu");

        panel.getChildren().add(heading);
        panel.getChildren().add(winner);
        panel.getChildren().add(raceTime);
        panel.getChildren().add(restart);
        panel.getChildren().add(backToMenu);

        panel.setMaxSize(350, VBox.USE_PREF_SIZE);

        panel.setStyle(
                "-fx-background-color: #A855F7;"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: #FFD700;"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 2;"
        );

        heading.setStyle(
                "-fx-font-size: 30px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #FFD700;"
        );

        winner.setStyle(
                "-fx-font-size: 26px;"
                + "-fx-text-fill: #172554;"
        );

        raceTime.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-text-fill: #CCCCCC;"
        );

        restart.setStyle(
                "-fx-background-color: #FFD700;"
                + "-fx-text-fill: #172554;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 8;"
        );

        backToMenu.setStyle(
                "-fx-background-color: #172554;"
                + "-fx-text-fill: #FFFFFF;"
                + "-fx-background-radius: 8;"
        );

        restart.setPrefWidth(200);
        backToMenu.setPrefWidth(200);

        panel.setVisible(false);
    }

    public void show(String winnerName, double finishTime) {

        winner.setText(winnerName);
        raceTime.setText("Time: " + finishTime + "s");
        panel.setVisible(true);
    }

    public void hide() {

        panel.setVisible(false);
    }

    public VBox getPanel() {

        return panel;
    }

    public Button getRestart() {

        return restart;
    }

    public Button getBackToMenu() {

        return backToMenu;
    }
}