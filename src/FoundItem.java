// FoundItem.java - an item that someone found (extends Item).
public class FoundItem extends Item {
    private Person finder;     // who found it
    private String location;   // where it was found (can be "Not given")

    public FoundItem(String itemName, String colour, Person finder, String location) {
        super(itemName, colour);
        this.finder = finder;
        this.location = location;
    }

    public Person getFinder() {
        return finder;
    }

    public String getLocation() {
        return location;
    }

    // Turn this object into one line of text for the file
    public String toFileLine() {
        String s = Constants.SEPARATOR;
        return finder.getName() + s + finder.getPhone() + s + finder.getEmail() + s
                + getItemName() + s + getColour() + s + location;
    }

    // Turn one line from the file back into an object (returns null if the line is bad)
    public static FoundItem fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 6) {
            return null;
        }
        Person p = new Person(parts[0], parts[1], parts[2]);
        return new FoundItem(parts[3], parts[4], p, parts[5]);
    }
}
