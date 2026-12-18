/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;
import com.racing.model.Track;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
/**
 *
 * @author fatma
 */
public class SelectionScene {
   private MainApp app;
    private VBox root;

    private VehiclePicker player1;
    private VehiclePicker player2;

    private ComboBox<Integer> lapsChoice;

    private Button startButton;

    public SelectionScene(MainApp app) {
        this.app = app;

        root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #1e2a38, #0d1117);");

        Label title = new Label("Racing Game");
        title.setStyle("-fx-font-size: 48px; -fx-font-weight: bold; -fx-text-fill: white;");

        player1 = new VehiclePicker("Player 1");
        player2 = new VehiclePicker("Player 2");

        HBox players = new HBox(30);
        players.setAlignment(Pos.CENTER);
        players.getChildren().addAll(player1, player2);

        lapsChoice = new ComboBox<>();
        lapsChoice.getItems().addAll(1, 3, 5);
        lapsChoice.setValue(3);

        startButton = new Button("Start Race");
        startButton.setStyle("-fx-background-color: #43a047; -fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 10 50;");

        Label lapsLabel = new Label("Number of Laps");
        lapsLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
        startButton.setOnAction(e -> {
            app.startRace(
                    player1.createVehicle(),
                    player2.createVehicle(),
                    lapsChoice.getValue());
        });

        root.getChildren().addAll(
            title,
            players,
            lapsLabel,
            lapsChoice,
            startButton
        );
    }

    public Scene getScene() {
        return new Scene(root, 1000, 700);
    }
}

