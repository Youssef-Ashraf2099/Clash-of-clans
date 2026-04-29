package model.buildings;

import exceptions.GameActionException;
import exceptions.InvalidActionException;
import model.units.SupportUnit;
import model.units.Archer;
import model.units.Footman;
import model.units.Cavalry;


public class Barracks extends Building {

	private boolean canRecruit;

    public Barracks() {
        super(400);
        this.canRecruit = true;
    }

    public boolean isCanRecruit() {
        return canRecruit;
    }

    public void setCanRecruit(boolean canRecruit) {
        this.canRecruit = canRecruit;
    }

    public void resetForNewTurn() {
        this.canRecruit = true;
    }

    @Override
    public void upgrade() throws GameActionException {
        
        if(getLevel()>=3)
        	throw new InvalidActionException("Barracks cannot be more than 3");
    
        setLevel(getLevel()+1);
    }
    public SupportUnit recruit(String s) throws GameActionException {
        // 1) Check if Barracks can recruit
        if (!canRecruit) {
            throw new InvalidActionException("Barracks already recruited this turn.");
        }

        // 2) Create the requested unit
        SupportUnit unit;
        switch(s.toLowerCase()) {
            case "archer":
                unit = new Archer();
                break;
            case "footman":
                unit = new Footman();
                break;
            case "cavalry":
                unit = new Cavalry();
                break;
            default:
                throw new InvalidActionException("Invalid unit type: " + s);
        }

        // 3) Set the unit's level equal to the Barracks level
        unit.setLevel(getLevel());

        // 4) Mark recruitment as used for this turn
        canRecruit = false;

        // 5) Return the unit
        return unit;
    }

	
}

