package io.github.wnhold01.dmvinfo;

public abstract class Vehicle {//ABSTRACT CLASS DECLARATION
    private final String vin; //INSTANCE VARIABLES
    private final int manufactureYear;//INSTANCE VARIABLES
    private final VehicleTypes vehicleTypes;

    public Vehicle(String vin, int manufactureYear, VehicleTypes vehicleTypes) { //CONSTRUCTOR
        this.vin = vin;
        this.manufactureYear = manufactureYear;
        this.vehicleTypes = vehicleTypes;
    }

    public String getVin() {//GETTER METHOD FOR VIN
        return vin;
    }
    public int getManufactureYear() {//GETTER METHOD FOR MANUFACTURE YEAR
        return manufactureYear;
    }

    public VehicleTypes getVehicleTypes() {//GETTER METHOD FOR VEHICLE TYPE
        return vehicleTypes;
    }

    public String toString() {//OVERRIDDEN TOSTRING METHOD
        StringBuilder sb = new StringBuilder();
        sb.append("Vehicle Information:\n");
        sb.append("VIN: ").append(vin).append("\n");
        sb.append("Manufacture Year: ").append(manufactureYear).append("\n");
        sb.append("Vehicle Type: ").append(vehicleTypes).append("\n");
        return sb.toString();

    }


    protected int toString(int tabLevel, StringBuilder sb){//PROTECTED TOSTRING METHOD TO BE USED BY SUBCLASSES
        String tabs = "\t".repeat(tabLevel);
        sb.append(tabs)
                .append("Vehicle Information:\n");
        String newTabs = "\t".repeat(tabLevel + 1);
        sb.append(newTabs)
                .append("VIN: ")
                .append(vin)
                .append("\n");
        sb.append(newTabs)
                .append("Manufacture Year: ")
                .append(manufactureYear)
                .append("\n");
        sb.append(vehicleTypes.toString(tabLevel + 1));
        return tabLevel + 1;//RETURNING THE NEW TAB LEVEL
    }
}
