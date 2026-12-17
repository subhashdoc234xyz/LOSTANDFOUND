// Item.java - base class. Every item has a name and a colour.
public class Item {
    private String itemName;
    private String colour;

    public Item(String itemName, String colour) {
        this.itemName = itemName;
        this.colour = colour;
    }

    public String getItemName() {
        return itemName;
    }

    public String getColour() {
        return colour;
    }
}
