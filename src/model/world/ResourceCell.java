package model.world;

public class ResourceCell extends Cell {

    private ResourceType type;   // must be named exactly "type"
    private int amount;          // must be named exactly "amount"

    public ResourceCell(ResourceType type, int amount) {
        super();
        this.type = type;
        this.amount = amount;
    }

    public ResourceType getType() {
        return type;
    }

    public int getAmount() {
        return amount;
    }
}