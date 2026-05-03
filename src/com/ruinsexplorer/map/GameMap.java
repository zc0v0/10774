package com.ruinsexplorer.map;

import com.ruinsexplorer.entities.Monster;
import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.items.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameMap {
    public static final int MAX_FLOORS = 5;
    private static final int MAP_WIDTH = 15;
    private static final int MAP_HEIGHT = 15;

    private Tile[][] tiles;
    private int floorNumber;
    private Random random;
    private List<Filter.FilterType> placedFilterDoorTypes;

    public GameMap(int floorNumber) {
        this.floorNumber = floorNumber;
        this.random = new Random();
        this.tiles = new Tile[MAP_WIDTH][MAP_HEIGHT];
        this.placedFilterDoorTypes = new ArrayList<>();
        generateMap();
    }

    private void generateMap() {
        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                tiles[x][y] = new Tile(Tile.TileType.WALL);
            }
        }

        generateMainCorridors();
        generateRooms();
        ensureConnectivity();
        placeStairs();
        placeFilterDoors();
        placeKeysAndFilters();
        placeMonsters();
        placeItems();
        placeDoors();
    }

    private void generateMainCorridors() {
        for (int x = 1; x < MAP_WIDTH - 1; x++) {
            tiles[x][7] = new Tile(Tile.TileType.FLOOR);
        }

        for (int y = 1; y < MAP_HEIGHT - 1; y++) {
            tiles[7][y] = new Tile(Tile.TileType.FLOOR);
        }

        for (int x = 1; x <= 7; x++) {
            tiles[x][1] = new Tile(Tile.TileType.FLOOR);
            tiles[x][2] = new Tile(Tile.TileType.FLOOR);
        }
        for (int y = 1; y <= 7; y++) {
            tiles[1][y] = new Tile(Tile.TileType.FLOOR);
            tiles[2][y] = new Tile(Tile.TileType.FLOOR);
        }

        for (int x = 7; x < MAP_WIDTH - 1; x++) {
            tiles[x][MAP_HEIGHT - 2] = new Tile(Tile.TileType.FLOOR);
            tiles[x][MAP_HEIGHT - 3] = new Tile(Tile.TileType.FLOOR);
        }
        for (int y = 7; y < MAP_HEIGHT - 1; y++) {
            tiles[MAP_WIDTH - 2][y] = new Tile(Tile.TileType.FLOOR);
            tiles[MAP_WIDTH - 3][y] = new Tile(Tile.TileType.FLOOR);
        }
    }

    private void generateRooms() {
        int roomCount = 3 + floorNumber;
        
        for (int i = 0; i < roomCount; i++) {
            int roomX = random.nextInt(MAP_WIDTH - 6) + 2;
            int roomY = random.nextInt(MAP_HEIGHT - 6) + 2;
            int roomWidth = random.nextInt(3) + 2;
            int roomHeight = random.nextInt(3) + 2;

            for (int x = roomX; x < Math.min(roomX + roomWidth, MAP_WIDTH - 1); x++) {
                for (int y = roomY; y < Math.min(roomY + roomHeight, MAP_HEIGHT - 1); y++) {
                    tiles[x][y] = new Tile(Tile.TileType.FLOOR);
                }
            }

            connectRoomToCorridor(roomX, roomY, roomWidth, roomHeight);
        }
    }

    private void connectRoomToCorridor(int roomX, int roomY, int roomWidth, int roomHeight) {
        int centerX = roomX + roomWidth / 2;
        int centerY = roomY + roomHeight / 2;

        if (random.nextBoolean()) {
            int corridorY = (centerY < 7) ? 7 : (centerY > 7) ? 7 : centerY;
            for (int y = Math.min(centerY, corridorY); y <= Math.max(centerY, corridorY); y++) {
                if (tiles[centerX][y].getType() == Tile.TileType.WALL) {
                    tiles[centerX][y] = new Tile(Tile.TileType.FLOOR);
                }
            }
        } else {
            int corridorX = (centerX < 7) ? 7 : (centerX > 7) ? 7 : centerX;
            for (int x = Math.min(centerX, corridorX); x <= Math.max(centerX, corridorX); x++) {
                if (tiles[x][centerY].getType() == Tile.TileType.WALL) {
                    tiles[x][centerY] = new Tile(Tile.TileType.FLOOR);
                }
            }
        }
    }

    private void ensureConnectivity() {
        boolean[][] visited = new boolean[MAP_WIDTH][MAP_HEIGHT];
        floodFill(1, 1, visited);

        for (int x = 1; x < MAP_WIDTH - 1; x++) {
            for (int y = 1; y < MAP_HEIGHT - 1; y++) {
                if (tiles[x][y].getType() == Tile.TileType.FLOOR && !visited[x][y]) {
                    connectToVisited(x, y, visited);
                }
            }
        }
    }

    private void floodFill(int startX, int startY, boolean[][] visited) {
        if (!isValidPosition(startX, startY)) return;
        if (visited[startX][startY]) return;
        if (tiles[startX][startY].getType() != Tile.TileType.FLOOR) return;

        visited[startX][startY] = true;

        floodFill(startX + 1, startY, visited);
        floodFill(startX - 1, startY, visited);
        floodFill(startX, startY + 1, visited);
        floodFill(startX, startY - 1, visited);
    }

    private void connectToVisited(int x, int y, boolean[][] visited) {
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        for (int dist = 1; dist < MAP_WIDTH; dist++) {
            for (int[] dir : directions) {
                int checkX = x + dir[0] * dist;
                int checkY = y + dir[1] * dist;
                
                if (isValidPosition(checkX, checkY) && visited[checkX][checkY]) {
                    if (dir[0] != 0) {
                        int start = Math.min(x, checkX);
                        int end = Math.max(x, checkX);
                        for (int cx = start; cx <= end; cx++) {
                            if (tiles[cx][y].getType() == Tile.TileType.WALL) {
                                tiles[cx][y] = new Tile(Tile.TileType.FLOOR);
                            }
                            visited[cx][y] = true;
                        }
                    } else {
                        int start = Math.min(y, checkY);
                        int end = Math.max(y, checkY);
                        for (int cy = start; cy <= end; cy++) {
                            if (tiles[x][cy].getType() == Tile.TileType.WALL) {
                                tiles[x][cy] = new Tile(Tile.TileType.FLOOR);
                            }
                            visited[x][cy] = true;
                        }
                    }
                    return;
                }
            }
        }
    }

    private void placeStairs() {
        int stairsX = MAP_WIDTH - 2;
        int stairsY = MAP_HEIGHT - 2;
        tiles[stairsX][stairsY] = new Tile(Tile.TileType.STAIRS);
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

            int attempts = 0;
            while (placed < filterDoorCount && attempts < 100) {
                int x = random.nextInt(MAP_WIDTH - 4) + 2;
                int y = random.nextInt(MAP_HEIGHT - 4) + 2;

                if (tiles[x][y].getType() == Tile.TileType.FLOOR && isGoodDoorPosition(x, y)) {
                    Filter.FilterType filterType = filterTypes[placed % filterTypes.length];
                    tiles[x][y] = new Tile(Tile.TileType.FILTER_DOOR, filterType);
                    placedFilterDoorTypes.add(filterType);
                    placed++;
                }
                attempts++;
            }
        }
    }

    private void placeKeysAndFilters() {
        int keyCount = 2 + floorNumber;
        int keysPlaced = 0;
        int attempts = 0;

        while (keysPlaced < keyCount && attempts < 100) {
            int x = random.nextInt(MAP_WIDTH - 2) + 1;
            int y = random.nextInt(MAP_HEIGHT - 2) + 1;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR && !(x <= 3 && y <= 3)) {
                tiles[x][y] = new Tile(Tile.TileType.ITEM, Item.createKey());
                keysPlaced++;
            }
            attempts++;
        }

        for (Filter.FilterType filterType : placedFilterDoorTypes) {
            boolean filterPlaced = false;
            attempts = 0;
            
            while (!filterPlaced && attempts < 100) {
                int x = random.nextInt(MAP_WIDTH - 2) + 1;
                int y = random.nextInt(MAP_HEIGHT - 2) + 1;

                if (tiles[x][y].getType() == Tile.TileType.FLOOR && !(x <= 3 && y <= 3)) {
                    Filter filter;
                    switch (filterType) {
                        case ND:
                            filter = Filter.createNDFilter();
                            break;
                        case LOW_LIGHT:
                            filter = Filter.createLowLightFilter();
                            break;
                        case POLARIZER:
                            filter = Filter.createPolarizerFilter();
                            break;
                        case COLOR_CORRECTION:
                            filter = Filter.createColorCorrectionFilter();
                            break;
                        default:
                            filter = Filter.createNDFilter();
                    }
                    tiles[x][y] = new Tile(Tile.TileType.ITEM, filter);
                    filterPlaced = true;
                }
                attempts++;
            }
        }
    }

    private void placeMonsters() {
        int monsterCount = 2 + floorNumber;
        int placed = 0;
        int attempts = 0;

        while (placed < monsterCount && attempts < 100) {
            int x = random.nextInt(MAP_WIDTH - 2) + 1;
            int y = random.nextInt(MAP_HEIGHT - 2) + 1;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR && !(x <= 3 && y <= 3)) {
                Monster monster = getRandomMonster();
                tiles[x][y] = new Tile(Tile.TileType.MONSTER, monster);
                placed++;
            }
            attempts++;
        }

        if (floorNumber == MAX_FLOORS) {
            int bossX = MAP_WIDTH - 4;
            int bossY = MAP_HEIGHT - 4;
            if (tiles[bossX][bossY].getType() == Tile.TileType.FLOOR) {
                tiles[bossX][bossY] = new Tile(Tile.TileType.MONSTER, Monster.createBossMonster());
            }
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
        int itemCount = 2 + floorNumber;
        int placed = 0;
        int attempts = 0;

        while (placed < itemCount && attempts < 100) {
            int x = random.nextInt(MAP_WIDTH - 2) + 1;
            int y = random.nextInt(MAP_HEIGHT - 2) + 1;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR) {
                Item item = getRandomUsefulItem();
                tiles[x][y] = new Tile(Tile.TileType.ITEM, item);
                placed++;
            }
            attempts++;
        }
    }

    private Item getRandomUsefulItem() {
        int roll = random.nextInt(6);
        switch (roll) {
            case 0:
            case 1:
                return Item.createShutterRepair(50 + random.nextInt(100));
            case 2:
            case 3:
                return Item.createApertureUpgrade(5 + random.nextInt(10));
            case 4:
            case 5:
                return Item.createFocalUpgrade(10 + random.nextInt(20));
            default:
                return Item.createShutterRepair(50);
        }
    }

    private void placeDoors() {
        if (floorNumber == 1) return;
        
        int doorCount = floorNumber - 1;
        int placed = 0;
        int attempts = 0;

        while (placed < doorCount && attempts < 100) {
            int x = random.nextInt(MAP_WIDTH - 4) + 2;
            int y = random.nextInt(MAP_HEIGHT - 4) + 2;

            if (tiles[x][y].getType() == Tile.TileType.FLOOR && isGoodDoorPosition(x, y)) {
                tiles[x][y] = new Tile(Tile.TileType.DOOR);
                placed++;
            }
            attempts++;
        }
    }

    private boolean isGoodDoorPosition(int x, int y) {
        boolean wallLeft = x > 0 && tiles[x - 1][y].getType() == Tile.TileType.WALL;
        boolean wallRight = x < MAP_WIDTH - 1 && tiles[x + 1][y].getType() == Tile.TileType.WALL;
        boolean wallUp = y > 0 && tiles[x][y - 1].getType() == Tile.TileType.WALL;
        boolean wallDown = y < MAP_HEIGHT - 1 && tiles[x][y + 1].getType() == Tile.TileType.WALL;

        return (wallLeft && wallRight) || (wallUp && wallDown);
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
