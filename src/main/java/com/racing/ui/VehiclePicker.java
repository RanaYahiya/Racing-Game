/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;
import com.racing.model.Bike;
import com.racing.model.SportsCar;
import com.racing.model.Truck;
import com.racing.model.Vehicle;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
/**
 *
 * @author fatma
 */
public class VehiclePicker extends VBox {
    

    private ComboBox<String> vehicleChoice;

    private ImageView vehicleImage;

    private ProgressBar speedBar;
    private ProgressBar accelerationBar;
    private ProgressBar handlingBar;

    private Label effectLabel;

    public VehiclePicker(String playerName) {

        setSpacing(10);

        Label title = new Label(playerName);

        vehicleChoice = new ComboBox<>();

        vehicleChoice.getItems().addAll(
            "SportsCar",
            "Truck",
            "Bike"
        );

        vehicleChoice.setValue("SportsCar");

        vehicleImage = new ImageView();

        vehicleImage.setFitWidth(180);
        vehicleImage.setFitHeight(120);
        vehicleImage.setPreserveRatio(true);

        speedBar = new ProgressBar();
        accelerationBar = new ProgressBar();
        handlingBar = new ProgressBar();

        effectLabel = new Label();

        vehicleChoice.setOnAction(e -> updateVehicle());

        getChildren().addAll(
            title,
            vehicleChoice,
            vehicleImage,
            new Label("Speed"),
            speedBar,
            new Label("Acceleration"),
            accelerationBar,
            new Label("Handling"),
            handlingBar,
            effectLabel
        );

        updateVehicle();
    }

    private void updateVehicle() {

        String choice = vehicleChoice.getValue();

        if (choice.equals("SportsCar")) {

            speedBar.setProgress(0.9);
            accelerationBar.setProgress(0.9);
            handlingBar.setProgress(0.7);

            effectLabel.setText("Special Effect: Turbo");

        }

        else if (choice.equals("Truck")) {

            speedBar.setProgress(0.5);
            accelerationBar.setProgress(0.4);
            handlingBar.setProgress(0.6);

            effectLabel.setText("Special Effect: Heavy vehicle");

        }

        else if (choice.equals("Bike")) {

            speedBar.setProgress(0.7);
            accelerationBar.setProgress(0.8);
            handlingBar.setProgress(0.9);

            effectLabel.setText("Special Effect: Bike ability");

        }
    }
}
    

