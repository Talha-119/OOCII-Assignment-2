package com.codurance.lsp;

public abstract class Vehicle {


    private boolean engineStarted = false;

    public void startEngine() {
        this.engineStarted = true;
    }

    public boolean engineIsStarted() {
        return engineStarted;
    }

    public void stopEngine() {
        this.engineStarted = false;
    }

    public void fillUpWithFuel() {
        // Default no-op for vehicles that do not use fuel.
    }

    public void chargeBattery() {
        // Default no-op for vehicles that do not use batteries.
    }


}
