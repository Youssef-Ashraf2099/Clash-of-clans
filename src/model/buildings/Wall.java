package model.buildings;

import exceptions.GameActionException;
import exceptions.InvalidActionException;

public class Wall extends Building{

	public Wall(){
	    super(500);	
	
	}

	@Override
    public void upgrade() throws GameActionException {
        
        if (getLevel() >= 3) {
            throw new InvalidActionException("wall cannot be upgraded beyond level 3.");
        }

        setLevel(getLevel() + 1);               
        setMaxHp(getMaxHp() + 250);             
        setCurrentHp(getCurrentHp() + 250);     
    }
}
