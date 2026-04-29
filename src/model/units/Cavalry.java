package model.units;

import exceptions.GameActionException;
import exceptions.InvalidActionException;

public class Cavalry extends SupportUnit{
 
	public Cavalry() {
        super(150, 3, 1, 30);
  
    }

	@Override
	public void upgrade() throws GameActionException {
		if (getLevel() >= 3) {
            throw new InvalidActionException("Palace cannot be upgraded beyond level 3.");
        }
		setLevel(getLevel() + 1);  
		     
	}

	
}
