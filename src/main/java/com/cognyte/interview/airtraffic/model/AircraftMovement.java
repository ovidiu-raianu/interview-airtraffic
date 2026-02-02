package com.cognyte.interview.airtraffic.model;

public class AircraftMovement {
    private String callSign;
    private MovementType movementType;
    private PriorityType priorityType;

    public AircraftMovement(){

    }

    public AircraftMovement(String callSign, MovementType movementType, PriorityType priorityType) {
        this.callSign=callSign;
        this.movementType=movementType;
        this.priorityType=priorityType;
    }

    public String getCallSign() {
        return callSign;
    }
    public void setCallSign(String callSign) {
        this.callSign = callSign;
    }
    public MovementType getMovementType() {
        return movementType;
    }
    public void setMovementType(MovementType movementType) {
        this.movementType = movementType;
    }
    public PriorityType getPriorityType() {
        return priorityType;
    }
    public void setPriorityType(PriorityType priorityType) {
        this.priorityType = priorityType;
    }
}