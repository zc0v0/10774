package com.ruinsexplorer.map;

import com.ruinsexplorer.entities.Monster;
import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.items.Item;

import java.util.Random;

public class GameMap {
    public static final int MAX_FLOORS = 5;
    private static final int MAP_WIDTH = 15;
    private static final int MAP_HEIGHT = 15;

    private Tile[][] tiles;
    private int floorNumber;
    private Random random;

    public GameMap(int floorNumber) {
        this.floorNumber = floorNumber;
        this.random = new Random();
        this.tiles = new Tile[MAP_WIDTH][MAP_HEIGHT];
        generateMap();
    }

    private void generateMap() {
        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                tiles[x][y] = new Tile(Tile.TileType.WALL);
            }
        }

        generateRoomsAndCorridors();
        placeStartPosition();
        placeStairs();
        placeMonsters();
        placeItems();
        placeDoors();
        placeFilterDoors();
    }

    private void generateRoomsAndCorridors() {
        for (int x = 1; x < MAP_WIDTH - 1; x++) {
            for (int y = 1; y < MAP_HEIGHT - 1; y++) {
                if (random.nextDouble() < 0.7) {
                    tiles[x][y] = new Tile(Tile.TileType.FLOOR);
                }
            }
        }

        for (int x = 1; x < MAP_WIDTH - 1; x++) {
            tiles[x][7] = new Tile(Tile.TileType.FLOOR);
        }

        for (int y = 1; y < MAP_HEIGHT - 1; y++) {
            tiles[7][y] = new Tile(Tile.TileType.FLOOR);
        }
    }

    private void placeStartPosition() {
        tiles[1][1] = new Tile(Tile.TileType.FLOOR);
        tiles[1][2] = new Tile(Tile.TileType.FLOOR);
        tiles[2][1] = new Tile(Tile.TileType.FLOOR);
    }

    private void placeStairs() {
        int stairsX = MAP_WIDTH - 2;
        int stairsY = MAP_HEIGHT - 2;
        tiles[stairsX][stairsY] = new Tile(Tile.TileType.STAIRS);
        tiles[stairsX - 1][stairsY] = new Tile(Tile.TileType.FLOOR);
        tiles[stairsX][stairsY - 1] = new Tile(Tile.TileType.FLOOR);
    }

    private void placeMonsters() {
        int monsterCount = 3 + floorNumber * 2;
        int placed = 0;

        while (placed < monsterCount) {
            int x = random.nextInt(MAP_WIDTH - 2) + 1;
            int y = random.nextInt(MAP_HEIGHT - 2) + 1;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR && !(x <= 2 && y <= 2)) {
                Monster monster = getRandomMonster();
                tiles[x][y] = new Tile(Tile.TileType.MONSTER, monster);
                placed++;
            }
        }

        if (floorNumber == MAX_FLOORS) {
            int bossX = MAP_WIDTH - 3;
            int bossY = MAP_HEIGHT - 3;
            tiles[bossX][bossY] = new Tile(Tile.TileType.MONSTER, Monster.createBossMonster());
        }
    }

    private Monster getRandomMonster() {
        int roll = random.nextInt(5);
        switch (roll) {
            case 0:
                return Monster.createWeakMonster();
            case 1:
                return Monster.createBrightMonster();
            case 2:
                return Monster.createDarkMonster();
            case 3:
                return Monster.createGlareMonster();
            case 4:
                return Monster.createColorShiftMonster();
            default:
                return Monster.createWeakMonster();
        }
    }

    private void placeItems() {
        int itemCount = 4 + floorNumber;
        int placed = 0;

        while (placed < itemCount) {
            int x = random.nextInt(MAP_WIDTH - 2) + 1;
            int y = random.nextInt(MAP_HEIGHT - 2) + 1;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR) {
                Item item = getRandomItem();
                tiles[x][y] = new Tile(Tile.TileType.ITEM, item);
                placed++;
            }
        }
    }

    private Item getRandomItem() {
        int roll = random.nextInt(10);
        switch (roll) {
            case 0:
                return Item.createKey();
            case 1:
            case 2:
                return Item.createShutterRepair(50 + random.nextInt(100));
            case 3:
            case 4:
                return Item.createApertureUpgrade(5 + random.nextInt(10));
            case 5:
            case 6:
                return Item.createFocalUpgrade(10 + random.nextInt(20));
            case 7:
                return Filter.createNDFilter();
            case 8:
                return Filter.createLowLightFilter();
            case 9:
                return Filter.createPolarizerFilter();
            default:
                return Item.createKey();
        }
    }

    private void placeDoors() {
        int doorCount = 2 + floorNumber;
        int placed = 0;

        while (placed < doorCount) {
            int x = random.nextInt(MAP_WIDTH - 2) + 1;
            int y = random.nextInt(MAP_HEIGHT - 2) + 1;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR && hasAdjacentWall(x, y)) {
                tiles[x][y] = new Tile(Tile.TileType.DOOR);
                placed++;
            }
        }
    }

    private void placeFilterDoors() {
        if (floorNumber >= 2) {
            int filterDoorCount = floorNumber - 1;
            int placed = 0;

            Filter.FilterType[] filterTypes = {
                Filter.FilterType.ND,
                Filter.FilterType.LOW_LIGHT,
                Filter.FilterType.POLARIZER,
                Filter.FilterType.COLOR_CORRECTION
            };

            while (placed < filterDoorCount) {
                int x = random.nextInt(MAP_WIDTH - 2) + 1;
                int y = random.nextInt(MAP_HEIGHT - 2) + 1;

                if (tiles[x][y].getType() == Tile.TileType.FLOOR && hasAdjacentWall(x, y)) {
                    Filter.FilterType filterType = filterTypes[random.nextInt(filterTypes.length)];
                    tiles[x][y] = new Tile(Tile.TileType.FILTER_DOOR, filterType);
                    placed++;
                }
            }
        }
    }

    private boolean hasAdjacentWall(int x, int y) {
        int wallCount = 0;
        if (x > 0 && tiles[x - 1][y].getType() == Tile.TileType.WALL) wallCount++;
        if (x < MAP_WIDTH - 1 && tiles[x + 1][y].getType() == Tile.TileType.WALL) wallCount++;
        if (y > 0 && tiles[x][y - 1].getType() == Tile.TileType.WALL) wallCount++;
        if (y < MAP_HEIGHT - 1 && tiles[x][y + 1].getType() == Tile.TileType.WALL) wallCount++;
        return wallCount >= 2;
    }

    public Tile getTile(int x, int y) {
        if (isValidPosition(x, y)) {
            return tiles[x][y];
        }
        return new Tile(Tile.TileType.WALL);
    }

    public void setTile(int x, int y, Tile tile) {
        if (isValidPosition(x, y)) {
            tiles[x][y] = tile;
        }
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < MAP_WIDTH && y >= 0 && y < MAP_HEIGHT;
    }

    public int getWidth() {
        return MAP_WIDTH;
    }

    public int getHeight() {
        return MAP_HEIGHT;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public Tile[][] getTiles() {
        return tiles;
    }
}
