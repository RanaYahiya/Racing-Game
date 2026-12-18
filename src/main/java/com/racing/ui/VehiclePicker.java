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
import javafx.scene.Node;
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
    
private static final double SPEED_SCALE = 250;
    private static final double ACCELERATION_SCALE = 125;
    private static final double HANDLING_SCALE = 220;

    private ComboBox<String> vehicleChoice;
    private ImageView vehicleImage;
    private ProgressBar speedBar;
    private ProgressBar accelerationBar;
    private ProgressBar handlingBar;
    private Label effectLabel;

    public VehiclePicker(String playerName) {
        super(10);
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #2a3441; -fx-background-radius: 15; -fx-padding: 25;");
        setPrefWidth(400);

        Label nameLabel = new Label(playerName);

        vehicleChoice = new ComboBox<>();
        vehicleChoice.getItems().addAll("Sports Car", "Truck", "Bike");
        vehicleChoice.setValue("Sports Car");

        vehicleImage = new ImageView();
        vehicleImage.setFitWidth(120);
        vehicleImage.setFitHeight(60);
        vehicleImage.setPreserveRatio(true);

        speedBar = new ProgressBar();
        accelerationBar = new ProgressBar();
        handlingBar = new ProgressBar();
        effectLabel = new Label();

        getChildren().addAll(
            nameLabel,
            vehicleChoice,
            vehicleImage,
            new Label("Speed"), speedBar,
            new Label("Acceleration"), accelerationBar,
            new Label("Handling"), handlingBar,
            effectLabel
        );

        for (Node child : getChildren()) {
            if (child instanceof Label) {
                child.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");
            }
        }
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 26px; -fx-font-weight: bold;");
        effectLabel.setStyle("-fx-text-fill: #fdd835; -fx-font-size: 15px;");
        effectLabel.setWrapText(true);
        vehicleChoice.setOnAction(e -> updateVehicle());
        updateVehicle();
    }

    // Builds a NEW vehicle object from whatever is selected
    public Vehicle createVehicle() {
        String choice = vehicleChoice.getValue();
        if (choice.equals("Truck")) {
            return new Truck();
        } else if (choice.equals("Bike")) {
            return new Bike();
        } else {
            return new SportsCar();
        }
    }

    public VBox getPanel() {
        return this;
    }

    // Refreshes the picture, the bars and the effect text
    private void updateVehicle() {
        Vehicle sample = createVehicle();

        try {
            vehicleImage.setImage(new Image(
                getClass().getResourceAsStream("/images/" + sample.getImageName())));
        } catch (Exception ex) {
            vehicleImage.setImage(null);
        }

        speedBar.setProgress(sample.getMaxSpeed() / SPEED_SCALE);
        accelerationBar.setProgress(sample.getAcceleration() / ACCELERATION_SCALE);
        handlingBar.setProgress(sample.getHandling() / HANDLING_SCALE);
        effectLabel.setText(sample.getSpecialEffect());
    }
}


   

    

