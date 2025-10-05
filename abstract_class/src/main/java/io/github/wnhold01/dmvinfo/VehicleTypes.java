package io.github.wnhold01.dmvinfo;
//ENUM CLASS DECLARATION FOR VEHICLE TYPES


public enum VehicleTypes {
    PASSENGER("Passenger"),
    MOTORCYCLE("Motorcycle"),
    BOAT("Boat"),
    TRAILER("Trailer");

    private final String displayName;//INSTANCE VARIABLE IS DECLARED HERE FOR ENUM VALUES TO USE

    VehicleTypes(String displayName) {//CONSTRUCTOR FOR ENUM
        this.displayName = displayName;//ASSIGNING THE PARAMETER TO THE INSTANCE VARIABLE
    }

    public String getDisplayName() {//GETTER METHOD FOR DISPLAY NAME
        return displayName;//RETURNING THE INSTANCE VARIABLE
    }

    public String toString(int tabLevel) {//OVERLOADED TOSTRING METHOD TO RETURN THE DISPLAY NAME WITH TABS
        String tabs = "\t".repeat(tabLevel);
        StringBuilder SB = new StringBuilder();//USING STRINGBUILDER FOR EFFICIENCY
        SB.append(tabs)
                .append("Vehicle Category: ")//APPEND MEANS TO ADD TO THE STRINGBUILDER
                .append(displayName)
                .append("\n");
        return SB.toString();//RETURNING THE STRINGBUILDER AS A STRING

    }


    @Override
    public String toString() {
        return toString(0);//CALLING THE OVERLOADED TOSTRING METHOD WITH 0 TABS
    }
}
