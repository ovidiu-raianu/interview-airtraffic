package com.cognyte.interview.airtraffic.app;

import com.cognyte.interview.airtraffic.model.Scheduler;

public class AppContext {

    private static volatile AppContext INSTANCE;

    private Scheduler scheduler;

    private AppContext() {}

    public static final AppContext getInstance() {
        if (INSTANCE == null) {
            synchronized (AppContext.class) {
                if (INSTANCE == null) {
                    INSTANCE = new AppContext();
                    INSTANCE.init();
                }
            }
        }
        return INSTANCE;
    }

    public Scheduler getScheduler() {
        return scheduler;
    }

    private void init() {
        /* instantiate scheduler with concrete class here */
    }
}