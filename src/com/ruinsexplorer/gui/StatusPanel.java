package com.ruinsexplorer.gui;

import com.ruinsexplorer.entities.Player;
import com.ruinsexplorer.game.GameEngine;
import com.ruinsexplorer.items.Filter;
import com.ruinsexplorer.map.GameMap;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.Map;

public class StatusPanel extends JPanel {
    private GameEngine gameEngine;
    private JLabel shutterLifeLabel;
    private JProgressBar shutterLifeBar;
    private JLabel levelLabel;
    private JLabel expLabel;
    private JLabel apertureLabel;
    private JLabel focalLabel;
    private JLabel keysLabel;
    private JLabel floorLabel;
    private JPanel filtersPanel;

    private static final Color COLOR_SHUTTER_GOOD = new Color(0, 200, 0);
    private static final Color COLOR_SHUTTER_WARNING = new Color(255, 165, 0);
    private static final Color COLOR_SHUTTER_DANGER = new Color(220, 20, 60);

    public StatusPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(200, 480));
        setBackground(new Color(40, 40, 40));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Border border = BorderFactory.createLineBorder(new Color(100, 100, 100));
        Border titledBorder = BorderFactory.createTitledBorder(border, "相机状态", 
            0, 0, new Font("Arial", Font.BOLD, 12), Color.WHITE);
        setBorder(titledBorder);

        add(createFloorPanel());
        add(Box.createVerticalStrut(10));
        add(createShutterLifePanel());
        add(Box.createVerticalStrut(10));
        add(createLevelPanel());
        add(Box.createVerticalStrut(10));
        add(createCameraSettingsPanel());
        add(Box.createVerticalStrut(10));
        add(createKeysPanel());
        add(Box.createVerticalStrut(10));
        add(createFiltersPanel());
        add(Box.createVerticalGlue());
        add(createHelpPanel());
    }

    private JPanel createFloorPanel() {
        JPanel panel = createSubPanel("当前楼层");
        
        floorLabel = new JLabel();
        floorLabel.setForeground(Color.WHITE);
        floorLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(floorLabel);
        
        return panel;
    }

    private JPanel createShutterLifePanel() {
        JPanel panel = createSubPanel("快门寿命");

        shutterLifeLabel = new JLabel();
        shutterLifeLabel.setForeground(Color.WHITE);
        shutterLifeLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        shutterLifeBar = new JProgressBar(0, 1000);
        shutterLifeBar.setStringPainted(true);
        shutterLifeBar.setForeground(COLOR_SHUTTER_GOOD);
        shutterLifeBar.setBackground(new Color(60, 60, 60));

        panel.add(shutterLifeLabel);
        panel.add(Box.createVerticalStrut(5));
        panel.add(shutterLifeBar);

        return panel;
    }

    private JPanel createLevelPanel() {
        JPanel panel = createSubPanel("等级");

        levelLabel = new JLabel();
        levelLabel.setForeground(Color.WHITE);
        levelLabel.setFont(new Font("Arial", Font.BOLD, 14));

        expLabel = new JLabel();
        expLabel.setForeground(Color.LIGHT_GRAY);
        expLabel.setFont(new Font("Arial", Font.PLAIN, 10));

        panel.add(levelLabel);
        panel.add(Box.createVerticalStrut(2));
        panel.add(expLabel);

        return panel;
    }

    private JPanel createCameraSettingsPanel() {
        JPanel panel = createSubPanel("相机设置");
        panel.setLayout(new GridLayout(2, 1, 5, 5));

        JPanel aperturePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        aperturePanel.setOpaque(false);
        JLabel apertureTitle = new JLabel("光圈: ");
        apertureTitle.setForeground(Color.LIGHT_GRAY);
        aperturePanel.add(apertureTitle);
        apertureLabel = new JLabel();
        apertureLabel.setForeground(new Color(100, 200, 255));
        apertureLabel.setFont(new Font("Arial", Font.BOLD, 12));
        aperturePanel.add(apertureLabel);

        JPanel focalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        focalPanel.setOpaque(false);
        JLabel focalTitle = new JLabel("焦段: ");
        focalTitle.setForeground(Color.LIGHT_GRAY);
        focalPanel.add(focalTitle);
        focalLabel = new JLabel();
        focalLabel.setForeground(new Color(255, 200, 100));
        focalLabel.setFont(new Font("Arial", Font.BOLD, 12));
        focalPanel.add(focalLabel);

        panel.add(aperturePanel);
        panel.add(focalPanel);

        return panel;
    }

    private JPanel createKeysPanel() {
        JPanel panel = createSubPanel("钥匙");

        keysLabel = new JLabel();
        keysLabel.setForeground(Color.WHITE);
        keysLabel.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(keysLabel);

        return panel;
    }

    private JPanel createFiltersPanel() {
        JPanel panel = createSubPanel("滤镜库存");
        panel.setLayout(new BorderLayout());

        filtersPanel = new JPanel();
        filtersPanel.setLayout(new BoxLayout(filtersPanel, BoxLayout.Y_AXIS));
        filtersPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(filtersPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.setPreferredSize(new Dimension(180, 100));

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createHelpPanel() {
        JPanel panel = createSubPanel("操作说明");
        panel.setLayout(new GridLayout(0, 1, 2, 2));

        String[] controls = {
            "↑↓←→ 或 WASD: 移动",
            "R: 重新开始游戏",
            "接触怪物: 自动战斗",
            "拾取物品: 走到物品上"
        };

        for (String control : controls) {
            JLabel label = new JLabel(control);
            label.setForeground(Color.LIGHT_GRAY);
            label.setFont(new Font("Arial", Font.PLAIN, 9));
            panel.add(label);
        }

        return panel;
    }

    private JPanel createSubPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        if (title != null && !title.isEmpty()) {
            JLabel titleLabel = new JLabel(title);
            titleLabel.setForeground(new Color(150, 150, 150));
            titleLabel.setFont(new Font("Arial", Font.BOLD, 10));
            titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(titleLabel);
            panel.add(Box.createVerticalStrut(3));
        }

        return panel;
    }

    public void updateStatus() {
        Player player = gameEngine.getPlayer();

        floorLabel.setText("第 " + gameEngine.getCurrentFloor() + " / " + GameMap.MAX_FLOORS + " 层");

        int shutterLife = player.getShutterLife();
        int maxShutterLife = player.getMaxShutterLife();
        double shutterPercent = (double) shutterLife / maxShutterLife * 100;

        shutterLifeLabel.setText(shutterLife + " / " + maxShutterLife + " 次");
        shutterLifeBar.setMaximum(maxShutterLife);
        shutterLifeBar.setValue(shutterLife);

        if (shutterPercent > 50) {
            shutterLifeBar.setForeground(COLOR_SHUTTER_GOOD);
        } else if (shutterPercent > 25) {
            shutterLifeBar.setForeground(COLOR_SHUTTER_WARNING);
        } else {
            shutterLifeBar.setForeground(COLOR_SHUTTER_DANGER);
        }

        levelLabel.setText("等级 " + player.getLevel());
        int expNeeded = player.getLevel() * 100;
        expLabel.setText("经验: " + player.getExperience() + " / " + expNeeded);

        apertureLabel.setText(String.format("%.1f", player.getCurrentAperture()));
        focalLabel.setText(String.format("%.0f mm", player.getCurrentFocalLength()));

        keysLabel.setText("钥匙数量: " + player.getKeys());

        updateFiltersPanel(player);
    }

    private void updateFiltersPanel(Player player) {
        filtersPanel.removeAll();

        Map<Filter.FilterType, Integer> filters = player.getFilters();
        
        if (filters.isEmpty()) {
            JLabel noFilters = new JLabel("(无滤镜)");
            noFilters.setForeground(Color.GRAY);
            noFilters.setFont(new Font("Arial", Font.ITALIC, 10));
            filtersPanel.add(noFilters);
        } else {
            for (Map.Entry<Filter.FilterType, Integer> entry : filters.entrySet()) {
                Filter.FilterType type = entry.getKey();
                int count = entry.getValue();

                JPanel filterRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
                filterRow.setOpaque(false);

                JLabel iconLabel = new JLabel(getFilterIcon(type));
                iconLabel.setForeground(getFilterColor(type));
                iconLabel.setFont(new Font("Arial", Font.BOLD, 12));

                JLabel nameLabel = new JLabel(type.getName() + " x" + count);
                nameLabel.setForeground(Color.WHITE);
                nameLabel.setFont(new Font("Arial", Font.PLAIN, 10));

                filterRow.add(iconLabel);
                filterRow.add(nameLabel);
                filtersPanel.add(filterRow);
            }
        }

        filtersPanel.revalidate();
        filtersPanel.repaint();
    }

    private String getFilterIcon(Filter.FilterType type) {
        switch (type) {
            case ND:
                return "◉";
            case LOW_LIGHT:
                return "☀";
            case POLARIZER:
                return "◎";
            case COLOR_CORRECTION:
                return "♦";
            case SOFT_FOCUS:
                return "○";
            default:
                return "●";
        }
    }

    private Color getFilterColor(Filter.FilterType type) {
        switch (type) {
            case ND:
                return new Color(100, 150, 255);
            case LOW_LIGHT:
                return new Color(255, 200, 100);
            case POLARIZER:
                return new Color(100, 255, 150);
            case COLOR_CORRECTION:
                return new Color(255, 150, 200);
            case SOFT_FOCUS:
                return new Color(200, 200, 200);
            default:
                return Color.WHITE;
        }
    }
}
