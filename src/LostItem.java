// LostItem.java - a lost item request made by an owner (extends Item).
public class LostItem extends Item {
    private String requestTime;  // when the owner searched
    private String result;       // FOUND, POSSIBLE or NOT FOUND

    public LostItem(String itemName, String colour, String requestTime, String result) {
        super(itemName, colour);
        this.requestTime = requestTime;
        this.result = result;
    }

    public String getRequestTime() {
        return requestTime;
    }

    public String getResult() {
        return result;
    }

    // Turn this request into one line of text for the file
    public String toFileLine() {
        String s = Constants.SEPARATOR;
        return requestTime + s + getItemName() + s + getColour() + s + result;
    }
}
