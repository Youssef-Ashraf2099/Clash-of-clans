package model.units;

	import exceptions.GameActionException;
import exceptions.InvalidActionException;
import model.units.Hero;
import model.units.HeroType;

	public class Monk extends Hero {

	    public Monk(String name, int maxHp, int maxActions, int range) {
	        super(name, HeroType.PACIFIST, maxHp, maxActions, range);
	    }
	    @Override
	    public void useSpecial(SupportUnit u) throws GameActionException{
          if (isSpecialOnCooldown())
               throw new InvalidActionException("Special action is on cooldown.");

	        // Monk-specific effect would go here, but requirement says only cooldown
	        setSpecialActionCooldown(2); // 2 turns
	    }
	}

