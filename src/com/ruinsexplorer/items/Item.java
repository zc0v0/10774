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
        return new Item(ItemType.KEY, "钥匙", "可以打开普通门", 1);
    }

    public static Item createShutterRepair(int amount) {
        return new Item(ItemType.SHUTTER_REPAIR, "快门维修套件", "恢复" + amount + "次快门寿命", amount);
    }

    public static Item createApertureUpgrade(int amount) {
        return new Item(ItemType.APERTURE_UPGRADE, "大光圈镜头", "光圈值+" + amount, amount);
    }

    public static Item createFocalUpgrade(int amount) {
        return new Item(ItemType.FOCAL_UPGRADE, "长焦镜头", "焦段+" + amount + "mm", amount);
    }
}
