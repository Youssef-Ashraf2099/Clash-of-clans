package model.buildings;

import exceptions.GameActionException;
import exceptions.InvalidActionException;

public class Tower extends Building{

	private int range;
    private boolean canAttack;

    public Tower() {
        super(200);
        this.range = 3;
        this.canAttack = true;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public boolean isCanAttack() {
        return canAttack;
    }

    public void setCanAttack(boolean canAttack) {
        this.canAttack = canAttack;
    }

    public void resetForNewTurn() {
        this.canAttack = true;
    }
    @Override
    public void upgrade() throws GameActionException {
        
        if (getLevel() >= 3) {
            throw new InvalidActionException("Tower cannot be upgraded beyond level 3.");
        }

        setLevel(getLevel() + 1);               
        setRange(range+1);  
    }
}
