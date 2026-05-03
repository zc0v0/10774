package com.ruinsexplorer;

import com.ruinsexplorer.game.GameEngine;
import com.ruinsexplorer.gui.GameWindow;

import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        System.setProperty("sun.stdout.encoding", "UTF-8");
        System.setProperty("sun.stderr.encoding", "UTF-8");
        
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8.name()));
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8.name()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            Font font = new Font("Microsoft YaHei", Font.PLAIN, 12);
            UIManager.put("Button.font", font);
            UIManager.put("Label.font", font);
            UIManager.put("TextField.font", font);
            UIManager.put("TextArea.font", font);
            UIManager.put("ComboBox.font", font);
            UIManager.put("List.font", font);
            UIManager.put("Table.font", font);
            UIManager.put("TitledBorder.font", font);
            UIManager.put("OptionPane.font", font);
            UIManager.put("Panel.font", font);
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            showSplashScreen();
        });
    }

    private static void showSplashScreen() {
        JWindow splashWindow = new JWindow();
        JPanel content = new JPanel();
        content.setLayout(new BorderLayout());
        content.setBackground(new java.awt.Color(30, 30, 30));
        content.setBorder(BorderFactory.createLineBorder(new java.awt.Color(100, 100, 100), 2));

        JLabel titleLabel = new JLabel("废墟探险摄影", JLabel.CENTER);
        titleLabel.setFont(new java.awt.Font("Microsoft YaHei", java.awt.Font.BOLD, 36));
        titleLabel.setForeground(new java.awt.Color(0, 191, 255));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));

        JLabel subtitleLabel = new JLabel("快门寿命就是你的生命", JLabel.CENTER);
        subtitleLabel.setFont(new java.awt.Font("Microsoft YaHei", java.awt.Font.ITALIC, 16));
        subtitleLabel.setForeground(new java.awt.Color(200, 200, 200));
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel descriptionLabel = new JLabel(
            "<html><div style='text-align: center; width: 400px;'>" +
            "使用光圈和焦段去中和极端光照怪物<br/>" +
            "拾取滤镜镜片穿透光污染屏障<br/>" +
            "精打细算每一次快门消耗" +
            "</div></html>",
            JLabel.CENTER
        );
        descriptionLabel.setFont(new java.awt.Font("Microsoft YaHei", java.awt.Font.PLAIN, 12));
        descriptionLabel.setForeground(new java.awt.Color(150, 150, 150));
        descriptionLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 30, 20));

        JButton startButton = new JButton("开始探险");
        startButton.setFont(new java.awt.Font("Microsoft YaHei", java.awt.Font.BOLD, 16));
        startButton.setBackground(new java.awt.Color(0, 150, 200));
        startButton.setForeground(java.awt.Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        startButton.addActionListener(e -> {
            splashWindow.dispose();
            startGame();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(startButton);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        content.add(titleLabel, BorderLayout.NORTH);
        content.add(subtitleLabel, BorderLayout.CENTER);
        content.add(descriptionLabel, BorderLayout.BEFORE_LINE_BEGINS);
        content.add(buttonPanel, BorderLayout.SOUTH);

        splashWindow.setContentPane(content);
        splashWindow.setSize(500, 350);
        splashWindow.setLocationRelativeTo(null);
        splashWindow.setVisible(true);
    }

    private static void startGame() {
        GameEngine gameEngine = new GameEngine();
        GameWindow gameWindow = new GameWindow(gameEngine);
        
        gameWindow.updateUI();
        gameWindow.setVisible(true);
    }
}
