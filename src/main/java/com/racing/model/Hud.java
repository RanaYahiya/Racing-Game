/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racing.model;

/**
 *
 * @author ihane
 */

import com.mycompany.trackobjects.model.Player;
import com.mycompany.trackobjects.model.Race;
import com.mycompany.trackobjects.model.Track;

import java.util.Locale;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

public class Hud {

    private static final Font FONT =
            Font.font("Arial", FontWeight.BOLD, 16);

    private static final Font TIMER_FONT =
            Font.font("Arial", FontWeight.BOLD, 28);

    private static final double MARGIN = 12;
    private static final double PANEL_WIDTH = 200;
    private static final double PANEL_HEIGHT = 96;
    private static final double TIMER_Y = 36;

    private static final Color[] PLAYER_COLORS = {
        Color.CYAN,
        Color.ORANGE
    };

    public void draw(GraphicsContext gc, Race race) {

        int totalLaps = race.getTotalLaps();

        drawPlayer(
                gc, MARGIN, MARGIN,
                race.getPlayer(0), totalLaps,
                PLAYER_COLORS[0]
        );

        drawPlayer(
                gc,
                Track.WIDTH - MARGIN - PANEL_WIDTH,
                MARGIN,
                race.getPlayer(1),
                totalLaps,
                PLAYER_COLORS[1]
        );

        drawTimer(gc, Track.WIDTH, race.getRaceTime());
    }

    private void drawPlayer(
            GraphicsContext gc,
            double x,
            double y,
            Player player,
            int totalLaps,
            Color color) {

        gc.setTextAlign(TextAlignment.LEFT);
        gc.setFont(FONT);

        gc.setFill(Color.rgb(0, 0, 0, 0.55));
        gc.fillRoundRect(
                x, y,
                PANEL_WIDTH, PANEL_HEIGHT,
                12, 12
        );

        gc.setFill(color);
        gc.fillText(player.getName(), x + 10, y + 22);

        gc.setFill(Color.WHITE);
        gc.fillText(
                player.getVehicle().getName(),
                x + 10, y + 44
        );

        if (player.isFinished()) {

            gc.fillText("FINISHED", x + 10, y + 66);

        } else {

            int lap = player.getCurrentLap(totalLaps);
            int speed = (int) Math.abs(
                    player.getVehicle().getSpeed()
            );

            gc.fillText(
                    "Lap " + lap + " / " + totalLaps,
                    x + 10, y + 66
            );

            gc.fillText(
                    "Speed: " + speed,
                    x + 10, y + 88
            );
        }
    }

    private void drawTimer(
            GraphicsContext gc,
            double canvasWidth,
            double seconds) {

        gc.setFont(TIMER_FONT);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setFill(Color.YELLOW);

        gc.fillText(
                formatTime(seconds),
                canvasWidth / 2,
                TIMER_Y
        );

        gc.setTextAlign(TextAlignment.LEFT);
    }

    public static String formatTime(double seconds) {

        int minutes = (int) (seconds / 60);
        double rest = seconds - minutes * 60;

        return String.format(
                Locale.US,
                "%d:%05.2f",
                minutes,
                rest
        );
    }
}

