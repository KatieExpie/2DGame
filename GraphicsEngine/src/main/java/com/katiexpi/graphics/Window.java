package com.katiexpi.graphics;

import com.katiexpi.graphics.events.WindowEvents;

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
        SWING_FRAME.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        SWING_FRAME.addWindowListener(new WindowEvents());

        SWING_FRAME.setLocationRelativeTo(null);
        SWING_FRAME.requestFocusInWindow();
        SWING_FRAME.setVisible(true);
    }

    public void destroy() {
        SWING_FRAME.dispose();
    }

    public String getTitle() {
        return SWING_FRAME.getTitle();
    }

    public int getWidth() {
        return SWING_FRAME.getWidth();
    }

    public int getHeight() {
        return SWING_FRAME.getHeight();
    }
}
