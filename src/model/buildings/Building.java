package model.buildings;

import model.world.Upgradeable;

public abstract class Building implements Upgradeable{ 
    private int maxHp;
    private int currentHp;
    private int level;

    public int getCurrentHp() {
        return currentHp;
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = Math.min(Math.max(currentHp, 0), maxHp);
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public Building(int maxHp) {
        this.maxHp = maxHp;
        currentHp = this.maxHp;
        level = 1;
    }

    public int getMaxHp() {
        return this.maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }
}