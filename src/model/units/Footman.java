package model.units;

import exceptions.GameActionException;
import exceptions.InvalidActionException;

public class Footman extends SupportUnit {
    private int level;

    public Footman() {
        super(200, 2, 1, 25);  // maxHp=200, maxActions=2, range=1, attackDmg=25
        this.level = 1;
        this.setCurrentHp(200);
        this.setActionsAvailable(2);
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

	@Override
	public void upgrade() throws GameActionException {
		if (getLevel() >= 3) {
            throw new InvalidActionException("Footman cannot be upgraded beyond level 3.");
        }
		setLevel(getLevel() + 1);  
		setMaxHp(getMaxHp() + 50);             
        setCurrentHp(getCurrentHp() + 50);  
		
	}

  
}
