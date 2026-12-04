package com.katiexpi.graphics;

import javax.swing.*;
import java.awt.*;

public class Window {
    private final JFrame SWING_FRAME = new JFrame();

    public Window() {
        SWING_FRAME.setTitle("Window");
        SWING_FRAME.setSize(800, 800);

        setDefaults();
    }

    public Window(String title, int width, int height) {
        SWING_FRAME.setTitle(title);
        SWING_FRAME.setSize(width, height);

        setDefaults();
    }

    public Window(String title, Dimension dimension) {
        SWING_FRAME.setTitle(title);
        SWING_FRAME.setSize(dimension);

        setDefaults();
    }

    private void setDefaults() {
        SWING_FRAME.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        SWING_FRAME.setLocationRelativeTo(null);
        SWING_FRAME.setVisible(true);
    }
}
