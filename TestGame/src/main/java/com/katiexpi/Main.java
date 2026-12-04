package com.katiexpi;

import com.katiexpi.graphics.Window;
import com.katiexpi.graphics.events.Event;
import com.katiexpi.graphics.events.EventType;

import java.util.List;


public class Main {
    static void main() {
        Window window = new Window("Game", 1280, 720);

        boolean isRunning = true;
        while (isRunning) {
            List<EventType> events = Event.poll();
            for (EventType type : events) {
                if (type == EventType.WINDOW_QUIT) {
                    isRunning = false;
                    break;
                }
            }
        }

        window.destroy();
    }
}
