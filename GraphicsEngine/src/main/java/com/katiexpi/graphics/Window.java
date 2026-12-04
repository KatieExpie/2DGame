package com.katiexpi.graphics;

import com.katiexpi.graphics.events.Event;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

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
        SWING_FRAME.setLocationRelativeTo(null);
        SWING_FRAME.requestFocusInWindow();
        SWING_FRAME.setVisible(true);
    }

    public void destroy() {
        SWING_FRAME.dispose();
    }

    public void addEventListener(Event event) {
        SWING_FRAME.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.OPEN);
            }

            @Override
            public void windowClosing(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.QUIT);
            }

            @Override
            public void windowClosed(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.CLOSED);
            }

            @Override
            public void windowIconified(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.MINIMIZED);
            }

            @Override
            public void windowDeiconified(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.UNMINIMIZED);
            }

            @Override
            public void windowActivated(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.ACTIVATED);
            }

            @Override
            public void windowDeactivated(WindowEvent e) {
                event.setWindowEvent(com.katiexpi.graphics.events.WindowEvent.DEACTIVATED);
            }
        });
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
