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
     private VBox root;

    private VehiclePicker player1;
    private VehiclePicker player2;

    private ComboBox<Integer> lapsChoice;

    private Button startButton;

    public SelectionScene() {

        root = new VBox(20);

        Label title = new Label("Racing Game");

        // Create the two player panels
        player1 = new VehiclePicker("Player 1");
        player2 = new VehiclePicker("Player 2");

        HBox players = new HBox(30);

        players.getChildren().addAll(
            player1,
            player2
        );

        // Select number of laps
        lapsChoice = new ComboBox<>();

        lapsChoice.getItems().addAll(1, 3, 5);
        lapsChoice.setValue(3);

        // Start race button
        startButton = new Button("Start Race");

        startButton.setOnAction(e -> {

            // Get the selected vehicles
            // Get the number of laps
            // Start the race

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

