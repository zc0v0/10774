package com.ruinsexplorer.entities;

import com.ruinsexplorer.game.GameEngine.LightType;

public class Monster {
    private String name;
    private int health;
    private int maxHealth;
    private double lightIntensity;
    private LightType lightType;
    private int experience;
    private int x;
    private int y;

    public Monster(String name, int maxHealth, double lightIntensity, LightType lightType, int experience) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.lightIntensity = lightIntensity;
        this.lightType = lightType;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.min(health, maxHealth);
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public double getLightIntensity() {
        return lightIntensity;
    }

    public void setLightIntensity(double lightIntensity) {
        this.lightIntensity = lightIntensity;
    }

    public LightType getLightType() {
        return lightType;
    }

    public void setLightType(LightType lightType) {
        this.lightType = lightType;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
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

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    public boolean isDead() {
        return health <= 0;
    }

    public String getLightTypeDescription() {
        switch (lightType) {
            case EXTREME_BRIGHT:
                return "强光";
            case EXTREME_DARK:
                return "暗区";
            case GLARE:
                return "眩光";
            case COLOR_SHIFT:
                return "色偏";
            case NORMAL:
                return "普通";
            default:
                return "未知";
        }
    }

    public static Monster createWeakMonster() {
        return new Monster("快门幽灵", 50, 1.0, LightType.NORMAL, 20);
    }

    public static Monster createBrightMonster() {
        return new Monster("闪光掠食者", 80, 2.0, LightType.EXTREME_BRIGHT, 40);
    }

    public static Monster createDarkMonster() {
        return new Monster("暗角潜伏者", 80, 0.5, LightType.EXTREME_DARK, 40);
    }

    public static Monster createGlareMonster() {
        return new Monster("眩光畸变体", 100, 1.5, LightType.GLARE, 60);
    }

    public static Monster createColorShiftMonster() {
        return new Monster("色彩扭曲者", 120, 1.2, LightType.COLOR_SHIFT, 80);
    }

    public static Monster createBossMonster() {
        return new Monster("废墟守护者", 300, 2.5, LightType.GLARE, 200);
    }
}
