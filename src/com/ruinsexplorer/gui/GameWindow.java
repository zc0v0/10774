package com.ruinsexplorer.gui;

import com.ruinsexplorer.game.GameEngine;
import com.ruinsexplorer.map.GameMap;
import com.ruinsexplorer.map.Tile;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameWindow extends JFrame {
    private GameEngine gameEngine;
    private GameMapPanel mapPanel;
    private StatusPanel statusPanel;
    private MessagePanel messagePanel;

    public GameWindow(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("废墟探险摄影 - 快门寿命：" + gameEngine.getPlayer().getShutterLife());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        mapPanel = new GameMapPanel(gameEngine);
        statusPanel = new StatusPanel(gameEngine);
        messagePanel = new MessagePanel();

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(mapPanel, BorderLayout.CENTER);
        centerPanel.add(statusPanel, BorderLayout.EAST);

        add(centerPanel, BorderLayout.CENTER);
        add(messagePanel, BorderLayout.SOUTH);

        addKeyListener(new GameKeyListener());

        pack();
        setLocationRelativeTo(null);
        setFocusable(true);
        requestFocusInWindow();
    }

    public void updateUI() {
        mapPanel.repaint();
        statusPanel.updateStatus();
        messagePanel.updateMessages();
        
        setTitle("废墟探险摄影 - 第" + gameEngine.getCurrentFloor() + "层");
        
        if (gameEngine.isGameOver()) {
            showGameOver();
        } else if (gameEngine.isGameWon()) {
            showGameWon();
        }
    }

    private void showGameOver() {
        int option = JOptionPane.showOptionDialog(
            this,
            "快门寿命耗尽！游戏结束。\n是否重新开始？",
            "游戏结束",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.ERROR_MESSAGE,
            null,
            new String[]{"重新开始", "退出"},
            "重新开始"
        );
        
        if (option == JOptionPane.YES_OPTION) {
            gameEngine.restartGame();
            updateUI();
            messagePanel.clearMessages();
            messagePanel.addMessage("游戏重新开始！祝你好运！");
        } else {
            System.exit(0);
        }
    }

    private void showGameWon() {
        int option = JOptionPane.showOptionDialog(
            this,
            "恭喜你成功探险了所有废墟！\n快门寿命剩余：" + gameEngine.getPlayer().getShutterLife() + "\n是否再玩一次？",
            "游戏胜利！",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            new String[]{"再玩一次", "退出"},
            "再玩一次"
        );
        
        if (option == JOptionPane.YES_OPTION) {
            gameEngine.restartGame();
            updateUI();
            messagePanel.clearMessages();
            messagePanel.addMessage("新的探险开始了！");
        } else {
            System.exit(0);
        }
    }

    private class GameKeyListener extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int keyCode = e.getKeyCode();
            
            switch (keyCode) {
                case KeyEvent.VK_UP:
                case KeyEvent.VK_W:
                    gameEngine.movePlayer(0, -1);
                    break;
                case KeyEvent.VK_DOWN:
                case KeyEvent.VK_S:
                    gameEngine.movePlayer(0, 1);
                    break;
                case KeyEvent.VK_LEFT:
                case KeyEvent.VK_A:
                    gameEngine.movePlayer(-1, 0);
                    break;
                case KeyEvent.VK_RIGHT:
                case KeyEvent.VK_D:
                    gameEngine.movePlayer(1, 0);
                    break;
                case KeyEvent.VK_R:
                    if (JOptionPane.showConfirmDialog(GameWindow.this, 
                        "确定要重新开始游戏吗？", "确认", 
                        JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        gameEngine.restartGame();
                        messagePanel.clearMessages();
                        messagePanel.addMessage("游戏重新开始！");
                    }
                    break;
            }
            
            updateUI();
        }
    }
}
