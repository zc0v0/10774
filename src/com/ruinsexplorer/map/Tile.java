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
                return "废墟地板";
            case WALL:
                return "破损的墙壁";
            case DOOR:
                return "普通门（需要钥匙）";
            case FILTER_DOOR:
                return "滤镜屏障（需要" + (requiredFilter != null ? requiredFilter.getName() : "特殊滤镜") + "）";
            case STAIRS:
                return "通往下一层的楼梯";
            case ITEM:
                return item != null ? item.getName() : "空地板";
            case MONSTER:
                return monster != null ? monster.getName() : "空地板";
            default:
                return "未知区域";
        }
    }
}
