package com.ruinsexplorer.items;

public class Item {
    private ItemType type;
    private String name;
    private String description;
    private int value;

    public enum ItemType {
        KEY,
        SHUTTER_REPAIR,
        APERTURE_UPGRADE,
        FOCAL_UPGRADE,
        FILTER
    }

    public Item(ItemType type, String name, String description, int value) {
        this.type = type;
        this.name = name;
        this.description = description;
        this.value = value;
    }

    public ItemType getType() {
        return type;
    }

    public void setType(ItemType type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public static Item createKey() {
        return new Item(ItemType.KEY, "\u94a5\u5319", "\u53ef\u4ee5\u6253\u5f00\u666e\u901a\u95e8", 1);
    }

    public static Item createShutterRepair(int amount) {
        return new Item(ItemType.SHUTTER_REPAIR, "\u5feb\u95e8\u7ef4\u4fee\u5957\u4ef6", "\u6062\u590d" + amount + "\u6b21\u5feb\u95e8\u5bff\u547d", amount);
    }

    public static Item createApertureUpgrade(int amount) {
        return new Item(ItemType.APERTURE_UPGRADE, "\u5927\u5149\u5708\u955c\u5934", "\u5149\u5708\u503c+" + amount, amount);
    }

    public static Item createFocalUpgrade(int amount) {
        return new Item(ItemType.FOCAL_UPGRADE, "\u957f\u7126\u955c\u5934", "\u7126\u6bb5+" + amount + "mm", amount);
    }
}
