package model.units;

import exceptions.GameActionException;
import exceptions.InvalidActionException;

	public class Archer extends SupportUnit {

	    public Archer() {
	        super(100, 2, 3, 35);
	    }

		@Override
		public void upgrade() throws GameActionException{
			  if (getLevel() >= 3) {
		            throw new InvalidActionException("Archer cannot be upgraded beyond level 3.");
		        }

			setLevel(getLevel() + 1);               
		        setRange(getRange()+1);  
			
		}

		
	}

