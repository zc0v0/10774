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
        
        setTitle("\u5e9f\u589f\u63a2\u9669\u6444\u5f71 - \u7b2c" + gameEngine.getCurrentFloor() + "\u5c42");
        
        if (gameEngine.isGameOver()) {
            showGameOver();
        } else if (gameEngine.isGameWon()) {
            showGameWon();
        }
    }

    private void showGameOver() {
        int option = JOptionPane.showOptionDialog(
            this,
            "\u5feb\u95e8\u5bff\u547d\u8017\u5c3d\uff01\u6e38\u620f\u7ed3\u675f\u3002\n\u662f\u5426\u91cd\u65b0\u5f00\u59cb\uff1f",
            "\u6e38\u620f\u7ed3\u675f",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.ERROR_MESSAGE,
            null,
            new String[]{"\u91cd\u65b0\u5f00\u59cb", "\u9000\u51fa"},
            "\u91cd\u65b0\u5f00\u59cb"
        );
        
        if (option == JOptionPane.YES_OPTION) {
            gameEngine.restartGame();
            updateUI();
            messagePanel.clearMessages();
            messagePanel.addMessage("\u6e38\u620f\u91cd\u65b0\u5f00\u59cb\uff01\u795d\u4f60\u597d\u8fd0\uff01");
        } else {
            System.exit(0);
        }
    }

    private void showGameWon() {
        int option = JOptionPane.showOptionDialog(
            this,
            "\u606d\u559c\u4f60\u6210\u529f\u63a2\u9669\u4e86\u6240\u6709\u5e9f\u589f\uff01\n\u5feb\u95e8\u5bff\u547d\u5269\u4f59\uff1a" + gameEngine.getPlayer().getShutterLife() + "\n\u662f\u5426\u518d\u73a9\u4e00\u6b21\uff1f",
            "\u6e38\u620f\u80dc\u5229\uff01",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            new String[]{"\u518d\u73a9\u4e00\u6b21", "\u9000\u51fa"},
            "\u518d\u73a9\u4e00\u6b21"
        );
        
        if (option == JOptionPane.YES_OPTION) {
            gameEngine.restartGame();
            updateUI();
            messagePanel.clearMessages();
            messagePanel.addMessage("\u65b0\u7684\u63a2\u9669\u5f00\u59cb\u4e86\uff01");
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
