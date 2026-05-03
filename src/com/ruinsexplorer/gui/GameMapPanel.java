package com.ruinsexplorer.gui;

import com.ruinsexplorer.entities.Monster;
import com.ruinsexplorer.entities.Player;
import com.ruinsexplorer.game.GameEngine;
import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.items.Item;
import com.ruinsexplorer.map.GameMap;
import com.ruinsexplorer.map.Tile;

import javax.swing.*;
import java.awt.*;

public class GameMapPanel extends JPanel {
    private GameEngine gameEngine;
    private static final int TILE_SIZE = 32;
    private static final int MAP_WIDTH = 15;
    private static final int MAP_HEIGHT = 15;

    private static final Color COLOR_WALL = new Color(70, 70, 70);
    private static final Color COLOR_FLOOR = new Color(139, 119, 101);
    private static final Color COLOR_PLAYER = new Color(0, 191, 255);
    private static final Color COLOR_MONSTER = new Color(220, 20, 60);
    private static final Color COLOR_ITEM = new Color(255, 215, 0);
    private static final Color COLOR_DOOR = new Color(160, 82, 45);
    private static final Color COLOR_FILTER_DOOR = new Color(138, 43, 226);
    private static final Color COLOR_STAIRS = new Color(0, 255, 127);

    public GameMapPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setPreferredSize(new Dimension(MAP_WIDTH * TILE_SIZE, MAP_HEIGHT * TILE_SIZE));
        setBackground(new Color(30, 30, 30));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        GameMap gameMap = gameEngine.getGameMap();
        Player player = gameEngine.getPlayer();
        Tile[][] tiles = gameMap.getTiles();

        for (int x = 0; x < MAP_WIDTH; x++) {
            for (int y = 0; y < MAP_HEIGHT; y++) {
                Tile tile = tiles[x][y];
                int px = x * TILE_SIZE;
                int py = y * TILE_SIZE;

                drawTile(g2d, tile, px, py);
            }
        }

        int playerX = player.getX() * TILE_SIZE;
        int playerY = player.getY() * TILE_SIZE;
        drawPlayer(g2d, playerX, playerY);

        drawGrid(g2d);
    }

    private void drawTile(Graphics2D g2d, Tile tile, int x, int y) {
        Tile.TileType type = tile.getType();

        switch (type) {
            case WALL:
                g2d.setColor(COLOR_WALL);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                g2d.setColor(new Color(50, 50, 50));
                g2d.drawRect(x + 2, y + 2, TILE_SIZE - 4, TILE_SIZE - 4);
                break;

            case FLOOR:
                g2d.setColor(COLOR_FLOOR);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                g2d.setColor(new Color(120, 100, 80));
                g2d.fillOval(x + 8, y + 8, 4, 4);
                g2d.fillOval(x + 20, y + 18, 3, 3);
                break;

            case DOOR:
                g2d.setColor(COLOR_FLOOR);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                g2d.setColor(COLOR_DOOR);
                g2d.fillRect(x + 4, y + 2, TILE_SIZE - 8, TILE_SIZE - 4);
                g2d.setColor(new Color(100, 60, 30));
                g2d.fillRect(x + 6, y + 4, TILE_SIZE - 12, TILE_SIZE - 8);
                g2d.setColor(new Color(255, 200, 100));
                g2d.fillOval(x + 22, y + 14, 4, 4);
                break;

            case FILTER_DOOR:
                g2d.setColor(COLOR_FLOOR);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                g2d.setColor(COLOR_FILTER_DOOR);
                g2d.fillRect(x + 4, y + 2, TILE_SIZE - 8, TILE_SIZE - 4);
                g2d.setColor(new Color(100, 30, 180));
                g2d.fillRect(x + 6, y + 4, TILE_SIZE - 12, TILE_SIZE - 8);
                
                Filter.FilterType filterType = tile.getRequiredFilter();
                if (filterType != null) {
                    g2d.setColor(Color.WHITE);
                    g2d.setFont(new Font("Arial", Font.BOLD, 10));
                    String filterChar = getFilterChar(filterType);
                    FontMetrics fm = g2d.getFontMetrics();
                    int charX = x + (TILE_SIZE - fm.stringWidth(filterChar)) / 2;
                    int charY = y + (TILE_SIZE + fm.getAscent()) / 2 - 2;
                    g2d.drawString(filterChar, charX, charY);
                }
                break;

            case STAIRS:
                g2d.setColor(COLOR_FLOOR);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                g2d.setColor(COLOR_STAIRS);
                for (int i = 0; i < 4; i++) {
                    int stepY = y + 4 + i * 6;
                    int stepWidth = TILE_SIZE - 8 - i * 4;
                    g2d.fillRect(x + 4 + i * 2, stepY, stepWidth, 5);
                }
                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("Arial", Font.BOLD, 14));
                g2d.drawString(">", x + 12, y + 22);
                break;

            case ITEM:
                g2d.setColor(COLOR_FLOOR);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                Item item = tile.getItem();
                if (item != null) {
                    if (item instanceof Filter) {
                        g2d.setColor(new Color(100, 150, 255));
                        g2d.fillOval(x + 6, y + 6, 20, 20);
                        g2d.setColor(new Color(70, 100, 200));
                        g2d.fillOval(x + 8, y + 8, 16, 16);
                    } else {
                        g2d.setColor(COLOR_ITEM);
                        g2d.fillRect(x + 8, y + 8, 16, 16);
                        g2d.setColor(new Color(200, 170, 0));
                        g2d.drawRect(x + 8, y + 8, 16, 16);
                    }
                    
                    g2d.setColor(Color.WHITE);
                    g2d.setFont(new Font("Arial", Font.BOLD, 12));
                    String itemChar = getItemChar(item);
                    FontMetrics fm = g2d.getFontMetrics();
                    int charX = x + (TILE_SIZE - fm.stringWidth(itemChar)) / 2;
                    int charY = y + (TILE_SIZE + fm.getAscent()) / 2 - 2;
                    g2d.drawString(itemChar, charX, charY);
                }
                break;

            case MONSTER:
                g2d.setColor(COLOR_FLOOR);
                g2d.fillRect(x, y, TILE_SIZE, TILE_SIZE);
                Monster monster = tile.getMonster();
                if (monster != null) {
                    Color monsterColor = getMonsterColor(monster);
                    g2d.setColor(monsterColor);
                    g2d.fillOval(x + 4, y + 4, 24, 24);
                    g2d.setColor(new Color(255, 100, 100));
                    g2d.fillOval(x + 6, y + 6, 20, 20);
                    
                    g2d.setColor(Color.WHITE);
                    g2d.fillOval(x + 10, y + 10, 5, 5);
                    g2d.fillOval(x + 18, y + 10, 5, 5);
                    g2d.setColor(Color.BLACK);
                    g2d.fillOval(x + 11, y + 11, 3, 3);
                    g2d.fillOval(x + 19, y + 11, 3, 3);
                }
                break;
        }
    }

    private void drawPlayer(Graphics2D g2d, int x, int y) {
        g2d.setColor(COLOR_PLAYER);
        g2d.fillOval(x + 4, y + 4, 24, 24);
        g2d.setColor(new Color(0, 150, 200));
        g2d.fillOval(x + 6, y + 6, 20, 20);
        
        g2d.setColor(Color.BLACK);
        g2d.fillRect(x + 10, y + 12, 12, 8);
        g2d.setColor(new Color(100, 100, 100));
        g2d.fillOval(x + 12, y + 14, 8, 6);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 10));
        g2d.drawString("P", x + 13, y + 23);
    }

    private void drawGrid(Graphics2D g2d) {
        g2d.setColor(new Color(60, 60, 60, 100));
        for (int x = 0; x <= MAP_WIDTH; x++) {
            g2d.drawLine(x * TILE_SIZE, 0, x * TILE_SIZE, MAP_HEIGHT * TILE_SIZE);
        }
        for (int y = 0; y <= MAP_HEIGHT; y++) {
            g2d.drawLine(0, y * TILE_SIZE, MAP_WIDTH * TILE_SIZE, y * TILE_SIZE);
        }
    }

    private String getFilterChar(Filter.FilterType filterType) {
        switch (filterType) {
            case ND:
                return "N";
            case LOW_LIGHT:
                return "L";
            case POLARIZER:
                return "P";
            case COLOR_CORRECTION:
                return "C";
            case SOFT_FOCUS:
                return "S";
            default:
                return "?";
        }
    }

    private String getItemChar(Item item) {
        switch (item.getType()) {
            case KEY:
                return "K";
            case SHUTTER_REPAIR:
                return "R";
            case APERTURE_UPGRADE:
                return "A";
            case FOCAL_UPGRADE:
                return "F";
            case FILTER:
                return "L";
            default:
                return "?";
        }
    }

    private Color getMonsterColor(Monster monster) {
        switch (monster.getLightType()) {
            case EXTREME_BRIGHT:
                return new Color(255, 200, 50);
            case EXTREME_DARK:
                return new Color(50, 50, 100);
            case GLARE:
                return new Color(255, 150, 150);
            case COLOR_SHIFT:
                return new Color(150, 100, 200);
            case NORMAL:
            default:
                return COLOR_MONSTER;
        }
    }
}
