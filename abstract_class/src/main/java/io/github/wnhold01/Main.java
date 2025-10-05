package io.github.wnhold01;

import io.github.wnhold01.dmvinfo.passenger.ford.FordModel;
import io.github.wnhold01.dmvinfo.passenger.ford.Models;

public class Main {
    public static void main(String[] args) {
        FordModel vehicle = new FordModel(
                "1FTFW1E50JFB12345",
                2018,
                Models.F150
        );
        System.out.println(vehicle);
    }

}