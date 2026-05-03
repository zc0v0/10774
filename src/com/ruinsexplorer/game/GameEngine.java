package com.ruinsexplorer.game;

import com.ruinsexplorer.entities.Player;
import com.ruinsexplorer.entities.Monster;
import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.map.GameMap;
import com.ruinsexplorer.map.Tile;

import java.util.List;

public class GameEngine {
    private Player player;
    private GameMap gameMap;
    private boolean gameOver;
    private boolean gameWon;
    private int currentFloor;

    public GameEngine() {
        this.gameOver = false;
        this.gameWon = false;
        this.currentFloor = 1;
        initializeGame();
    }

    private void initializeGame() {
        player = new Player(1000, 50, 1.8, 50); // 1000次快门寿命，基础光圈50，焦段50mm
        gameMap = new GameMap(currentFloor);
    }

    public void movePlayer(int dx, int dy) {
        if (gameOver || gameWon) return;

        int newX = player.getX() + dx;
        int newY = player.getY() + dy;

        if (gameMap.isValidPosition(newX, newY)) {
            Tile tile = gameMap.getTile(newX, newY);

            switch (tile.getType()) {
                case WALL:
                    return;
                case DOOR:
                    handleDoor(tile, newX, newY);
                    return;
                case FILTER_DOOR:
                    handleFilterDoor(tile, newX, newY);
                    return;
                case STAIRS:
                    handleStairs();
                    return;
                case ITEM:
                    handleItem(tile, newX, newY);
                    break;
                case MONSTER:
                    handleMonster(tile, newX, newY);
                    return;
            }

            player.setPosition(newX, newY);
        }
    }

    private void handleDoor(Tile tile, int newX, int newY) {
        if (player.hasKey()) {
            player.useKey();
            gameMap.setTile(newX, newY, new Tile(Tile.TileType.FLOOR));
            player.setPosition(newX, newY);
        }
    }

    private void handleFilterDoor(Tile tile, int newX, int newY) {
        Filter.FilterType requiredFilter = tile.getRequiredFilter();
        if (player.hasFilter(requiredFilter)) {
            player.useFilter(requiredFilter);
            gameMap.setTile(newX, newY, new Tile(Tile.TileType.FLOOR));
            player.setPosition(newX, newY);
        }
    }

    private void handleStairs() {
        currentFloor++;
        if (currentFloor > GameMap.MAX_FLOORS) {
            gameWon = true;
        } else {
            gameMap = new GameMap(currentFloor);
            player.setPosition(1, 1);
        }
    }

    private void handleItem(Tile tile, int newX, int newY) {
        if (tile.getItem() != null) {
            player.pickupItem(tile.getItem());
            gameMap.setTile(newX, newY, new Tile(Tile.TileType.FLOOR));
        }
    }

    private void handleMonster(Tile tile, int newX, int newY) {
        Monster monster = tile.getMonster();
        if (monster != null) {
            CombatResult result = combat(player, monster);
            if (result.playerWins) {
                gameMap.setTile(newX, newY, new Tile(Tile.TileType.FLOOR));
                player.addExperience(monster.getExperience());
            } else {
                gameOver = true;
            }
        }
    }

    private CombatResult combat(Player player, Monster monster) {
        int shutterCost = calculateShutterCost(player, monster);
        
        if (player.getShutterLife() <= shutterCost) {
            return new CombatResult(false, "\u5feb\u95e8\u5bff\u547d\u4e0d\u8db3\uff01");
        }

        int damage = calculateDamage(player, monster);
        monster.takeDamage(damage);
        player.useShutter(shutterCost);

        if (monster.isDead()) {
            return new CombatResult(true, "\u51fb\u8d25\u4e86" + monster.getName() + "\uff01\u6d88\u8017\u5feb\u95e8\u5bff\u547d\uff1a" + shutterCost);
        } else {
            return combat(player, monster);
        }
    }

    private int calculateShutterCost(Player player, Monster monster) {
        int baseCost = 10;
        double lightIntensity = monster.getLightIntensity();
        
        double apertureFactor = player.getCurrentAperture() / 50.0;
        double focalFactor = player.getCurrentFocalLength() / 50.0;
        
        int cost = (int)(baseCost * lightIntensity * (1 / apertureFactor) * (1 / focalFactor));
        return Math.max(5, cost);
    }

    private int calculateDamage(Player player, Monster monster) {
        int baseDamage = 20;
        double lightIntensity = monster.getLightIntensity();
        LightType lightType = monster.getLightType();
        
        double apertureBonus = player.getCurrentAperture() / 50.0;
        double focalBonus = player.getCurrentFocalLength() / 50.0;
        
        double typeBonus = getLightTypeBonus(lightType, player);
        
        int damage = (int)(baseDamage * apertureBonus * focalBonus * typeBonus);
        return damage;
    }

    private double getLightTypeBonus(LightType lightType, Player player) {
        switch (lightType) {
            case EXTREME_BRIGHT:
                return player.hasFilter(Filter.FilterType.ND) ? 2.0 : 0.5;
            case EXTREME_DARK:
                return player.hasFilter(Filter.FilterType.LOW_LIGHT) ? 2.0 : 0.5;
            case GLARE:
                return player.hasFilter(Filter.FilterType.POLARIZER) ? 2.0 : 0.5;
            case COLOR_SHIFT:
                return player.hasFilter(Filter.FilterType.COLOR_CORRECTION) ? 2.0 : 0.5;
            default:
                return 1.0;
        }
    }

    public Player getPlayer() {
        return player;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isGameWon() {
        return gameWon;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void restartGame() {
        gameOver = false;
        gameWon = false;
        currentFloor = 1;
        initializeGame();
    }

    private static class CombatResult {
        boolean playerWins;
        String message;

        CombatResult(boolean playerWins, String message) {
            this.playerWins = playerWins;
            this.message = message;
        }
    }

    public enum LightType {
        EXTREME_BRIGHT,
        EXTREME_DARK,
        GLARE,
        COLOR_SHIFT,
        NORMAL
    }
}
