package model.world;

import model.units.Unit;

public class UnitCell extends Cell {
    private Unit unit;  // removed 'final' so setter can work

    public UnitCell(Unit unit) {
        super();
        this.unit = unit;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {  // added setter
        this.unit = unit;
    }
}