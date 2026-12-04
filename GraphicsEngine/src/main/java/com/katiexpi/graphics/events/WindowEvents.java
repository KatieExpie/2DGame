package com.katiexpi.graphics.events;

import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class WindowEvents implements WindowListener {
    @Override
    public void windowOpened(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_OPEN);
    }

    @Override
    public void windowClosing(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_QUIT);
    }

    @Override
    public void windowClosed(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_CLOSED);
    }

    @Override
    public void windowIconified(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_MINIMIZED);
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_MAXIMIZED);
    }

    @Override
    public void windowActivated(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_ACTIVATED);
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        Event.pushEvent(EventType.WINDOW_DEACTIVATED);
    }
}
