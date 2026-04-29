package engine;

import java.util.ArrayList;

import model.units.Unit;
import model.buildings.Building;
import model.units.Assassin;
import model.units.Diplomat;
import model.units.Hero;
import model.units.Monk;
import model.units.SupportUnit;
import model.units.Warchief;
import exceptions.GameActionException;
import exceptions.InvalidActionException;
import model.buildings.Wall;
import model.buildings.Tower;
import model.buildings.Barracks;




public class Player {
    private String name;
    private ArrayList<Unit> units;
    private ArrayList<Building> buildings;
    private int goldAmount;
    private int manpowerAmount;

    public Player(String name) {
        this.name = name;
        this.units = new ArrayList<>();
        this.buildings = new ArrayList<>();
        this.goldAmount = 700;
        this.manpowerAmount = 700;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Unit> getUnits() {
        return units;
    }

    public ArrayList<Building> getBuildings() {
        return buildings;
    }

    public int getGoldAmount() {
        return goldAmount;
    }

    public void setGoldAmount(int goldAmount) {
        this.goldAmount = goldAmount;
    }

    public int getManpowerAmount() {
        return manpowerAmount;
    }

    public void setManpowerAmount(int manpowerAmount) {
        this.manpowerAmount = manpowerAmount;
    }
    public void useSpecial(Hero h, SupportUnit u) throws GameActionException {
        if (!units.contains(h)) {
            throw new InvalidActionException("You do not control this hero.");
        }

        if ((h instanceof Monk || h instanceof Warchief) && !units.contains(u)) {
            throw new InvalidActionException("You do not control this support unit.");
        }

        if ((h instanceof Diplomat || h instanceof Assassin) && units.contains(u)) {
            throw new InvalidActionException("Cannot use special on a unit you control.");
        }

        if (h.isSpecialOnCooldown()) {
            throw new InvalidActionException("Hero special action is on cooldown.");
        }

        h.useSpecial(u);
    }
    
    public Wall buildWall(Hero h) throws GameActionException {
    	if(h==null){
    		throw new InvalidActionException();
    	}
        if (!units.contains(h)) {
            throw new InvalidActionException("You do not control this hero.");
        }

        if (goldAmount < 100) {
            throw new InvalidActionException("Not enough gold to build a wall.");
        }

        if (h.getActionsAvailable() < 1) {
            throw new InvalidActionException("Hero does not have enough action points.");
        }

        Wall wall = new Wall();
        goldAmount -= 100;
        h.setActionsAvailable(h.getActionsAvailable() - 1);
        buildings.add(wall);
        return wall;
    }
    
    public Tower buildTower(Hero h) throws GameActionException {
    	if(h==null){
    		throw new InvalidActionException();
    	}
    	
        if (!units.contains(h)) {
            throw new InvalidActionException("You do not control this hero.");
        }

        
        if (goldAmount < 100) {
            throw new InvalidActionException("Not enough gold to build a tower.");
        }

       
        if (h.getActionsAvailable() < 1) {
            throw new InvalidActionException("Hero does not have enough action points.");
        }

      
        goldAmount -= 100;                                     
        h.setActionsAvailable(h.getActionsAvailable() - 1);    

        Tower tower = new Tower();                        
        buildings.add(tower);                       
        return tower;                                          
    }

    public SupportUnit recruit(Barracks b, String s) throws GameActionException {
        
        if (!buildings.contains(b)) {
            throw new InvalidActionException("You do not control this barracks.");
        }

        
        if (manpowerAmount < 100) {
            throw new InvalidActionException("Not enough manpower to recruit.");
        }

        
        SupportUnit newUnit = b.recruit(s);

        
        manpowerAmount -= 100;

       
        units.add(newUnit);

        
        return newUnit;
    }
    
    public void upgradeUnit(SupportUnit u)throws GameActionException{
    	
    	if(!units.contains(u))
    		throw new InvalidActionException("units are not mine");
    	
    	if(manpowerAmount<50)
    		throw new InvalidActionException("Not enough manpower to recruit.");
    	
    	u.upgrade();
    		
    	manpowerAmount-=50;
    }
    public void upgradeBuilding(Building b)throws GameActionException{
    	
    if(!buildings.contains(b))
    	throw new InvalidActionException ("buildings are not mine");
    if(goldAmount<50)
    	throw new InvalidActionException("Not enough gold");
    b.upgrade();
    goldAmount-=50;
    }
}