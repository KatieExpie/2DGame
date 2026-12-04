package com.katiexpi.graphics.events;

public class Event {
    private WindowEvent windowEvent;

    public boolean isWindowEventCalled(WindowEvent event) {
        return windowEvent == event;
    }

    public void setWindowEvent(WindowEvent event) {
        windowEvent = event;
    }
}
