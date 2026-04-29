package model.units;


	import exceptions.GameActionException;
import exceptions.InvalidActionException;
import model.units.Hero;
import model.units.HeroType;

	public class Warchief extends Hero {
	    private int attackDmg;

	    public Warchief(String name, int maxHp, int maxActions, int range, int attackDmg) {
	        super(name, HeroType.AGGRESSOR, maxHp, maxActions, range);
	        this.attackDmg = attackDmg;
	    }

	    public int getAttackDmg() {
	        return attackDmg;
	    }
	
	 @Override
	    public void useSpecial(SupportUnit u) throws GameActionException{
    if (isSpecialOnCooldown())
         throw new InvalidActionException("Special action is on cooldown.");

	        // Warchief-specific effect would go here, but requirement says only cooldown
	        setSpecialActionCooldown(3); 
	    }
	}
