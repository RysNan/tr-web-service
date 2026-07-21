package com.example.demo.model;

public enum Grade {
    A(4.0),
    AB(3.5),
    B(3.0),
    BC(2.5),
    C(2.0),
    D(1.0),
    E(0.0);

    private final double bobot;

    Grade(double bobot) {
        this.bobot = bobot;
    }

    public double getBobot() {
        return bobot;
    }

    public boolean isLulus() {
        return this != E;
    }
}
