package entity;

public class Item {
    private int itemId;
    private String itemName;
    private String itemModel;
    private String itemColor;
    private int itemYear;
    private int itemQuantity;
    private double itemPrice;
    private int categoryId;

    public Item() {}

    public Item(String itemName, String itemModel, String itemColor, int itemYear,
                int itemQuantity, double itemPrice, int categoryId) {
        this.itemName = itemName; this.itemModel = itemModel; this.itemColor = itemColor;
        this.itemYear = itemYear; this.itemQuantity = itemQuantity;
        this.itemPrice = itemPrice; this.categoryId = categoryId;
    }

    public Item(int itemId, String itemName, String itemModel, String itemColor, int itemYear,
                int itemQuantity, double itemPrice, int categoryId) {
        this.itemId = itemId; this.itemName = itemName; this.itemModel = itemModel;
        this.itemColor = itemColor; this.itemYear = itemYear; this.itemQuantity = itemQuantity;
        this.itemPrice = itemPrice; this.categoryId = categoryId;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getItemModel() { return itemModel; }
    public void setItemModel(String itemModel) { this.itemModel = itemModel; }
    public String getItemColor() { return itemColor; }
    public void setItemColor(String itemColor) { this.itemColor = itemColor; }
    public int getItemYear() { return itemYear; }
    public void setItemYear(int itemYear) { this.itemYear = itemYear; }
    public int getItemQuantity() { return itemQuantity; }
    public void setItemQuantity(int itemQuantity) { this.itemQuantity = itemQuantity; }
    public double getItemPrice() { return itemPrice; }
    public void setItemPrice(double itemPrice) { this.itemPrice = itemPrice; }
    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
}
