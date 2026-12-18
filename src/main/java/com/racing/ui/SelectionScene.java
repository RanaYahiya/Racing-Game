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

        Label title = new Label("Racing Game");
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold;");

        player1 = new VehiclePicker("Player 1");
        player2 = new VehiclePicker("Player 2");

        HBox players = new HBox(30);
        players.setAlignment(Pos.CENTER);
        players.getChildren().addAll(player1, player2);

        lapsChoice = new ComboBox<>();
        lapsChoice.getItems().addAll(1, 3, 5);
        lapsChoice.setValue(3);

        startButton = new Button("Start Race");
        startButton.setOnAction(e -> {
            app.startRace(
                    player1.createVehicle(),
                    player2.createVehicle(),
                    lapsChoice.getValue());
        });

        root.getChildren().addAll(
            title,
            players,
            new Label("Number of Laps"),
            lapsChoice,
            startButton
        );
    }

    public Scene getScene() {
        return new Scene(root, 900, 600);
    }
}
