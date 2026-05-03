package com.ruinsexplorer.map;

import com.ruinsexplorer.entities.Monster;
import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.items.Item;

public class Tile {
    private TileType type;
    private Item item;
    private Monster monster;
    private Filter.FilterType requiredFilter;

    public enum TileType {
        FLOOR,
        WALL,
        DOOR,
        FILTER_DOOR,
        STAIRS,
        ITEM,
        MONSTER
    }

    public Tile(TileType type) {
        this.type = type;
        this.item = null;
        this.monster = null;
        this.requiredFilter = null;
    }

    public Tile(TileType type, Item item) {
        this.type = type;
        this.item = item;
        this.monster = null;
        this.requiredFilter = null;
    }

    public Tile(TileType type, Monster monster) {
        this.type = type;
        this.item = null;
        this.monster = monster;
        this.requiredFilter = null;
    }

    public Tile(TileType type, Filter.FilterType requiredFilter) {
        this.type = type;
        this.item = null;
        this.monster = null;
        this.requiredFilter = requiredFilter;
    }

    public TileType getType() {
        return type;
    }

    public void setType(TileType type) {
        this.type = type;
    }

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public Monster getMonster() {
        return monster;
    }

    public void setMonster(Monster monster) {
        this.monster = monster;
    }

    public Filter.FilterType getRequiredFilter() {
        return requiredFilter;
    }

    public void setRequiredFilter(Filter.FilterType requiredFilter) {
        this.requiredFilter = requiredFilter;
    }

    public String getSymbol() {
        switch (type) {
            case FLOOR:
                return ".";
            case WALL:
                return "#";
            case DOOR:
                return "+";
            case FILTER_DOOR:
                return "@";
            case STAIRS:
                return ">";
            case ITEM:
                return item != null ? "!" : ".";
            case MONSTER:
                return monster != null ? "M" : ".";
            default:
                return "?";
        }
    }

    public String getDescription() {
        switch (type) {
            case FLOOR:
                return "\u5e9f\u589f\u5730\u677f";
            case WALL:
                return "\u7834\u635f\u7684\u5899\u58c1";
            case DOOR:
                return "\u666e\u901a\u95e8\uff08\u9700\u8981\u94a5\u5319\uff09";
            case FILTER_DOOR:
                return "\u6ee4\u955c\u5c4f\u969c\uff08\u9700\u8981" + (requiredFilter != null ? requiredFilter.getName() : "\u7279\u6b8a\u6ee4\u955c") + "\uff09";
            case STAIRS:
                return "\u901a\u5f80\u4e0b\u4e00\u5c42\u7684\u697c\u68af";
            case ITEM:
                return item != null ? item.getName() : "\u7a7a\u5730\u677f";
            case MONSTER:
                return monster != null ? monster.getName() : "\u7a7a\u5730\u677f";
            default:
                return "\u672a\u77e5\u533a\u57df";
        }
    }
}
