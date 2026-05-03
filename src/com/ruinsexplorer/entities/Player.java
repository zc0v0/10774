package com.ruinsexplorer.entities;

import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.items.Item;

import java.util.HashMap;
import java.util.Map;

public class Player {
    private int shutterLife;
    private int maxShutterLife;
    private double currentAperture;
    private double currentFocalLength;
    private int x;
    private int y;
    private int keys;
    private Map<Filter.FilterType, Integer> filters;
    private int experience;
    private int level;

    public Player(int maxShutterLife, double initialAperture, double initialFocalLength, int startingPosition) {
        this.maxShutterLife = maxShutterLife;
        this.shutterLife = maxShutterLife;
        this.currentAperture = initialAperture;
        this.currentFocalLength = initialFocalLength;
        this.x = 1;
        this.y = 1;
        this.keys = 0;
        this.filters = new HashMap<>();
        this.experience = 0;
        this.level = 1;
    }

    public int getShutterLife() {
        return shutterLife;
    }

    public void setShutterLife(int shutterLife) {
        this.shutterLife = Math.min(shutterLife, maxShutterLife);
    }

    public int getMaxShutterLife() {
        return maxShutterLife;
    }

    public void setMaxShutterLife(int maxShutterLife) {
        this.maxShutterLife = maxShutterLife;
    }

    public double getCurrentAperture() {
        return currentAperture;
    }

    public void setCurrentAperture(double currentAperture) {
        this.currentAperture = Math.max(1.0, Math.min(100.0, currentAperture));
    }

    public double getCurrentFocalLength() {
        return currentFocalLength;
    }

    public void setCurrentFocalLength(double currentFocalLength) {
        this.currentFocalLength = Math.max(10.0, Math.min(200.0, currentFocalLength));
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getKeys() {
        return keys;
    }

    public void setKeys(int keys) {
        this.keys = keys;
    }

    public boolean hasKey() {
        return keys > 0;
    }

    public void useKey() {
        if (keys > 0) {
            keys--;
        }
    }

    public Map<Filter.FilterType, Integer> getFilters() {
        return new HashMap<>(filters);
    }

    public boolean hasFilter(Filter.FilterType filterType) {
        return filters.getOrDefault(filterType, 0) > 0;
    }

    public void addFilter(Filter.FilterType filterType) {
        filters.put(filterType, filters.getOrDefault(filterType, 0) + 1);
    }

    public void useFilter(Filter.FilterType filterType) {
        if (hasFilter(filterType)) {
            int count = filters.get(filterType);
            if (count == 1) {
                filters.remove(filterType);
            } else {
                filters.put(filterType, count - 1);
            }
        }
    }

    public int getExperience() {
        return experience;
    }

    public void addExperience(int exp) {
        this.experience += exp;
        checkLevelUp();
    }

    public int getLevel() {
        return level;
    }

    private void checkLevelUp() {
        int expNeeded = level * 100;
        if (experience >= expNeeded) {
            level++;
            experience -= expNeeded;
            maxShutterLife += 100;
            shutterLife = maxShutterLife;
            currentAperture += 5;
            currentFocalLength += 5;
        }
    }

    public void useShutter(int amount) {
        this.shutterLife = Math.max(0, this.shutterLife - amount);
    }

    public void pickupItem(Item item) {
        switch (item.getType()) {
            case KEY:
                keys++;
                break;
            case SHUTTER_REPAIR:
                shutterLife = Math.min(shutterLife + item.getValue(), maxShutterLife);
                break;
            case APERTURE_UPGRADE:
                currentAperture += item.getValue();
                currentAperture = Math.min(currentAperture, 100.0);
                break;
            case FOCAL_UPGRADE:
                currentFocalLength += item.getValue();
                currentFocalLength = Math.min(currentFocalLength, 200.0);
                break;
            case FILTER:
                if (item instanceof Filter) {
                    addFilter(((Filter) item).getFilterType());
                }
                break;
        }
    }
}
