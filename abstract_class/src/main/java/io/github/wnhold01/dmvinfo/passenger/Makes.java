package io.github.wnhold01.dmvinfo.passenger;

public enum Makes {
    CHEVROLET("Chevrolet"),
    FORD("Ford"),
    TOYOTA("Toyota"),
    HONDA("Honda");

    private final String displayName;//INSTANCE VARIABLE IS DECLARED HERE FOR ENUM VALUES TO USE

    Makes(String displayName) {//CONSTRUCTOR FOR ENUM
        this.displayName = displayName;//ASSIGNING THE PARAMETER TO THE INSTANCE VARIABLE
    }

    public String getDisplayName() {//GETTER METHOD FOR DISPLAY NAME
        return displayName;//RETURNING THE INSTANCE VARIABLE
    }

    @Override
    public String toString() {
        return displayName;//OVERRIDDEN TOSTRING METHOD TO RETURN THE DISPLAY NAME
    }

}
