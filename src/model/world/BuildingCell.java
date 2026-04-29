package model.world;

import model.buildings.Building;

public class BuildingCell extends Cell {
    private  Building building;

    public BuildingCell(Building building) {
        super();  // calls Cell constructor
        this.building = building;
    }

    public Building getBuilding() {
        return building;
    }
}