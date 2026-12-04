package com.katiexpi.graphics.events;

import java.util.*;

public class Event {
    private static final List<EventType> EVENT_TYPES = new ArrayList<>();

    public static void pushEvent(EventType event) {
        EVENT_TYPES.add(event);
    }

    public static synchronized List<EventType> poll() {
        List<EventType> types = new ArrayList<>(EVENT_TYPES);
        EVENT_TYPES.clear();
        return types;
    }
}
