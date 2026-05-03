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
                return "\u5f3a\u5149";
            case EXTREME_DARK:
                return "\u6697\u533a";
            case GLARE:
                return "\u7729\u5149";
            case COLOR_SHIFT:
                return "\u8272\u504f";
            case NORMAL:
                return "\u666e\u901a";
            default:
                return "\u672a\u77e5";
        }
    }

    public static Monster createWeakMonster() {
        return new Monster("\u5feb\u95e8\u5e7d\u7075", 50, 1.0, LightType.NORMAL, 20);
    }

    public static Monster createBrightMonster() {
        return new Monster("\u95ea\u5149\u63a0\u98df\u8005", 80, 2.0, LightType.EXTREME_BRIGHT, 40);
    }

    public static Monster createDarkMonster() {
        return new Monster("\u6697\u89d2\u6f5c\u4f0f\u8005", 80, 0.5, LightType.EXTREME_DARK, 40);
    }

    public static Monster createGlareMonster() {
        return new Monster("\u7729\u5149\u7578\u53d8\u4f53", 100, 1.5, LightType.GLARE, 60);
    }

    public static Monster createColorShiftMonster() {
        return new Monster("\u8272\u5f69\u626d\u66f2\u8005", 120, 1.2, LightType.COLOR_SHIFT, 80);
    }

    public static Monster createBossMonster() {
        return new Monster("\u5e9f\u589f\u5b88\u62a4\u8005", 300, 2.5, LightType.GLARE, 200);
    }
}
