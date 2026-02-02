package com.cognyte.interview.airtraffic.model;

import java.time.Instant;
import java.time.LocalDate;

/**
 * A contract for any mechanism that is able to handle schedules in an airport.
 */
public interface Scheduler {

    /**
     * Provides the schedule of a day.
     */
    Schedule getSchedule(LocalDate day);

    /**
     * Provides the schedule of a precise interval.
     */
    Schedule getSchedule(Instant fromInclusive, Instant toExclusive);

    /**
     * Generates a schedule from a workload of aircraft movements.
     */
    Schedule createSchedule(AircraftMovements aircraftMovements);

    /**
     * Merges two schedules together.
     */
    Schedule mergeSchedules(Schedule dominantSchedule, Schedule recendingSchedule);

}