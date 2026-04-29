package model.units;

import exceptions.GameActionException;

public abstract class Hero extends Unit {
    private  String name;
    private  HeroType type;  
    private int level;
    private int specialActionCooldown;

    public Hero(String name, HeroType type, int maxHp, int maxActions, int range) {
        super(maxHp, maxActions, range);
        this.name = name;
        this.type = type;
        this.level = 1;
        this.specialActionCooldown = 0;
    }
    public boolean isSpecialOnCooldown() {
        return specialActionCooldown > 0;
    }
    public String getName() {
        return name;
    }

    public HeroType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getSpecialActionCooldown() {
        return specialActionCooldown;
    }

    public void setSpecialActionCooldown(int cooldown) {
        this.specialActionCooldown = cooldown;
    }
    
    public abstract void useSpecial(SupportUnit u) throws GameActionException;

}