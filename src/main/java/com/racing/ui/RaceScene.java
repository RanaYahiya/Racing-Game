/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.ui;

import com.racing.model.Race;
import com.racing.model.Track;
import com.racing.model.Player;
import com.racing.model.Vehicle;
import com.racing.model.TrackObject;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.util.HashSet;
import java.util.HashMap;

public class RaceScene {

    private MainApp app;
    private Race race;
    private Scene scene;
    private StackPane root;
    private Canvas canvas;
    private GraphicsContext gc;
    private WinnerPopup popup;
    private Hud hud;
    private AnimationTimer timer;
    private long lastTime;
    private HashSet<KeyCode> pressedKeys;
    private HashMap<String, Image> images;

    public RaceScene(MainApp app, Vehicle vehicle1,Vehicle vehicle2, int laps) {
        
        this.app = app;

        Track track = new Track();

        Player player1 = new Player("Player 1", vehicle1);
        Player player2 = new Player("Player 2", vehicle2);

        race = new Race(track, player1, player2, laps);

        pressedKeys = new HashSet<>();
        images = new HashMap<>();

        canvas = new Canvas(Track.WIDTH, Track.HEIGHT);
        gc = canvas.getGraphicsContext2D();

        popup = new WinnerPopup();
        hud = new Hud();

        root = new StackPane();
        root.setFocusTraversable(true);

        root.getChildren().add(canvas);
        root.getChildren().add(popup.getPanel());

        scene = new Scene(root, Track.WIDTH, Track.HEIGHT);

        setupKeyboard();
        setupTimer();
        setupButtons();
    }

    private void setupKeyboard() {

        scene.setOnKeyPressed(event -> {

            KeyCode key = event.getCode();
            pressedKeys.add(key);
        });

        scene.setOnKeyReleased(event -> {

            KeyCode key = event.getCode();
            pressedKeys.remove(key);
        });
    }

    private void sendInput() {

        boolean w = pressedKeys.contains(KeyCode.W);
        boolean s = pressedKeys.contains(KeyCode.S);
        boolean a = pressedKeys.contains(KeyCode.A);
        boolean d = pressedKeys.contains(KeyCode.D);

        race.setInput(0, w, s, a, d);

        boolean up = pressedKeys.contains(KeyCode.UP);
        boolean down = pressedKeys.contains(KeyCode.DOWN);
        boolean left = pressedKeys.contains(KeyCode.LEFT);
        boolean right = pressedKeys.contains(KeyCode.RIGHT);

        race.setInput(1, up, down, left, right);
    }

    private void setupTimer() {

        timer = new AnimationTimer() {

            @Override
            public void handle(long now) {

                if (lastTime != 0) {

                    double dt = (now - lastTime) / 1000000000.0;

                    sendInput();
                    race.update(dt);
                    draw();

                    if (race.isFinished()) {
                        finishRace();
                    }
                }

                lastTime = now;
            }
        };
    }

    private void finishRace() {

        timer.stop();

        Player winningPlayer = race.getWinner();

        popup.show(winningPlayer.getName(),
                winningPlayer.getFinishTime());
    }

    public void start() {

        pressedKeys.clear();
        lastTime = 0;

        root.requestFocus();

        draw();
        timer.start();
    }

    public Scene getScene() {

        return scene;
    }

    private void setupButtons() {

        popup.getRestart().setOnAction(event -> {

            race.restart();
            popup.hide();
            start();
        });

        popup.getBackToMenu().setOnAction(event -> {

            timer.stop();
            pressedKeys.clear();
            app.showSelection();
        });
    }

    private Image loadImage(String fileName) {

        if (images.containsKey(fileName)) {

            return images.get(fileName);
        }

        Image image = new Image(
                getClass().getResourceAsStream(
                        "/images/" + fileName)
        );

        images.put(fileName, image);

        return image;
    }

    private void drawTrack() {

        Track track = race.getTrack();

        Image trackImage = loadImage(track.getImageName());

        gc.drawImage(trackImage, 0, 0,
                Track.WIDTH, Track.HEIGHT);
    }

    private void drawObjects() {

        Track track = race.getTrack();

        for (TrackObject object : track.getObjects()) {

            if (object.isActive()) {

                Image image = loadImage(object.getImageName());

                gc.drawImage(image,
                        object.getX(),
                        object.getY(),
                        object.getWidth(),
                        object.getHeight());
            }
        }
    }

    private void drawVehicle(Player player) {

        Vehicle vehicle = player.getVehicle();

        Image image = loadImage(vehicle.getImageName());

        double x = vehicle.getX();
        double y = vehicle.getY();
        double width = vehicle.getWidth();
        double height = vehicle.getHeight();

        gc.save();

        gc.translate(x, y);
        gc.rotate(vehicle.getHeading());

        if (vehicle.getHeading() > 90 && vehicle.getHeading() < 270) {
            gc.scale(1, -1);
        }

        gc.drawImage(image, -width / 2, -height / 2,
                width, height);

        gc.restore();
    }

    private void drawCountdown() {

        String message;

        if (race.isCountdown()) {

            message = String.valueOf(
                    race.getCountdownNumber()
            );

        } else if (race.showGo()) {

            message = "GO!";

        } else {

            return;
        }

        gc.save();

        gc.setFont(new Font(100));
        gc.setFill(Color.WHITE);
        gc.setTextAlign(TextAlignment.CENTER);

        gc.fillText(message,
                Track.WIDTH / 2.0,
                Track.HEIGHT / 2.0);

        gc.restore();
    }

    private void draw() {

        gc.clearRect(0, 0, Track.WIDTH, Track.HEIGHT);

        drawTrack();
        drawObjects();

        Player player1 = race.getPlayer(0);
        Player player2 = race.getPlayer(1);

        drawVehicle(player1);
        drawVehicle(player2);

        hud.draw(gc, race);
        drawCountdown();
    }
}