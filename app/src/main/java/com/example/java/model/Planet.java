package com.example.java.model;

public class Planet {
    private String planetName;
    private String planetDesc;

    public Planet(String planetName, String planetDesc) {
        this.planetName = planetName;
        this.planetDesc = planetDesc;
    }

    public String getPlanetName() {
        return planetName;
    }

    public void setPlanetName(String planetName) {
        this.planetName = planetName;
    }

    public String getPlanetDesc() {
        return planetDesc;
    }

    public void setPlanetDesc(String planetDesc) {
        this.planetDesc = planetDesc;
    }
}
