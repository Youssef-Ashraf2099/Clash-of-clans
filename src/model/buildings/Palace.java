package model.buildings;

import exceptions.GameActionException;
import exceptions.InvalidActionException;

public class Palace extends Building{

	public Palace() {
		super(1000);
		
	}

	  @Override
	    public void upgrade() throws GameActionException {
	        
	        if (getLevel() >= 3) {
	            throw new InvalidActionException("Palace cannot be upgraded beyond level 3.");
	        }

	        setLevel(getLevel() + 1);               
	        setMaxHp(getMaxHp() + 500);             
	        setCurrentHp(getCurrentHp() + 500);     
	    }

	
	

}
