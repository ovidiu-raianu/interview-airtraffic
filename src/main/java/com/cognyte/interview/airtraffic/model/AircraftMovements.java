package com.cognyte.interview.airtraffic.model;

import java.util.Set;

/**
 * A representation of an unordered collection of airplanes coming in and/or out of an airport.
 */
public interface AircraftMovements {

    Set<AircraftMovement> getAirplaneMovements();
}