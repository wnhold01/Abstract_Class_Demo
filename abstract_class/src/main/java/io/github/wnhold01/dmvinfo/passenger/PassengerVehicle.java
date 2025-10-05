package io.github.wnhold01.dmvinfo.passenger;//PACKAGE DECLARATION

import io.github.wnhold01.dmvinfo.Vehicle;//IMPORTING THE VEHICLE CLASS

import io.github.wnhold01.dmvinfo.VehicleTypes;//IMPORTING THE VEHICLE TYPES ENUM

//SUBCLASS DECLARATION EXTENDING THE VEHICLE CLASS
public abstract class PassengerVehicle extends Vehicle {
    private final Makes make;//INSTANCE VARIABLE FOR MAKE

    //SUBCLASS CONSTRUCTOR DECLARATION
    public PassengerVehicle(
            String vin,
            int manufactureYear,
            Makes make
    ) {
        //SUPERCLASS CONSTRUCTOR CALL
        super(
                vin,
                manufactureYear,
                VehicleTypes.PASSENGER
        );
        this.make = make;
    }
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("Make: ").append(make).append("\n");
        return sb.toString();
    }

    @Override
    protected int toString(int tabLevel, StringBuilder sb){
        int newTabLevel = super.toString(tabLevel, sb);
        String tabs = "\t".repeat(newTabLevel);
        sb.append(tabs)
                .append("Make: ")
                .append(make)
                .append("\n");
        return newTabLevel + 1;

    }
}
