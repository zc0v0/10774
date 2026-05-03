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
        Border titledBorder = BorderFactory.createTitledBorder(border, "\u76f8\u673a\u72b6\u6001", 
            0, 0, FontManager.getTitleFont(), Color.WHITE);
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
        JPanel panel = createSubPanel("\u5f53\u524d\u697c\u5c42");
        
        floorLabel = new JLabel();
        floorLabel.setForeground(Color.WHITE);
        floorLabel.setFont(FontManager.getFont(Font.BOLD, 16f));
        panel.add(floorLabel);
        
        return panel;
    }

    private JPanel createShutterLifePanel() {
        JPanel panel = createSubPanel("\u5feb\u95e8\u5bff\u547d");

        shutterLifeLabel = new JLabel();
        shutterLifeLabel.setForeground(Color.WHITE);
        shutterLifeLabel.setFont(FontManager.getDefaultFont());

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
        JPanel panel = createSubPanel("\u7b49\u7ea7");

        levelLabel = new JLabel();
        levelLabel.setForeground(Color.WHITE);
        levelLabel.setFont(FontManager.getFont(Font.BOLD, 14f));

        expLabel = new JLabel();
        expLabel.setForeground(Color.LIGHT_GRAY);
        expLabel.setFont(FontManager.getFont(Font.PLAIN, 10f));

        panel.add(levelLabel);
        panel.add(Box.createVerticalStrut(2));
        panel.add(expLabel);

        return panel;
    }

    private JPanel createCameraSettingsPanel() {
        JPanel panel = createSubPanel("\u76f8\u673a\u8bbe\u7f6e");
        panel.setLayout(new GridLayout(2, 1, 5, 5));

        JPanel aperturePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        aperturePanel.setOpaque(false);
        JLabel apertureTitle = new JLabel("\u5149\u5708: ");
        apertureTitle.setForeground(Color.LIGHT_GRAY);
        aperturePanel.add(apertureTitle);
        apertureLabel = new JLabel();
        apertureLabel.setForeground(new Color(100, 200, 255));
        apertureLabel.setFont(FontManager.getFont(Font.BOLD, 12f));
        aperturePanel.add(apertureLabel);

        JPanel focalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        focalPanel.setOpaque(false);
        JLabel focalTitle = new JLabel("\u7126\u6bb5: ");
        focalTitle.setForeground(Color.LIGHT_GRAY);
        focalPanel.add(focalTitle);
        focalLabel = new JLabel();
        focalLabel.setForeground(new Color(255, 200, 100));
        focalLabel.setFont(FontManager.getFont(Font.BOLD, 12f));
        focalPanel.add(focalLabel);

        panel.add(aperturePanel);
        panel.add(focalPanel);

        return panel;
    }

    private JPanel createKeysPanel() {
        JPanel panel = createSubPanel("\u94a5\u5319");

        keysLabel = new JLabel();
        keysLabel.setForeground(Color.WHITE);
        keysLabel.setFont(FontManager.getFont(Font.BOLD, 12f));
        panel.add(keysLabel);

        return panel;
    }

    private JPanel createFiltersPanel() {
        JPanel panel = createSubPanel("\u6ee4\u955c\u5e93\u5b58");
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
        JPanel panel = createSubPanel("\u64cd\u4f5c\u8bf4\u660e");
        panel.setLayout(new GridLayout(0, 1, 2, 2));

        String[] controls = {
            "\u2191\u2193\u2190\u2192 \u6216 WASD: \u79fb\u52a8",
            "R: \u91cd\u65b0\u5f00\u59cb\u6e38\u620f",
            "\u63a5\u89e6\u602a\u7269: \u81ea\u52a8\u6218\u6597",
            "\u62fe\u53d6\u7269\u54c1: \u8d70\u5230\u7269\u54c1\u4e0a"
        };

        for (String control : controls) {
            JLabel label = new JLabel(control);
            label.setForeground(Color.LIGHT_GRAY);
            label.setFont(FontManager.getFont(Font.PLAIN, 9f));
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
            titleLabel.setFont(FontManager.getFont(Font.BOLD, 10f));
            titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(titleLabel);
            panel.add(Box.createVerticalStrut(3));
        }

        return panel;
    }

    public void updateStatus() {
        Player player = gameEngine.getPlayer();

        floorLabel.setText("\u7b2c " + gameEngine.getCurrentFloor() + " / " + GameMap.MAX_FLOORS + " \u5c42");

        int shutterLife = player.getShutterLife();
        int maxShutterLife = player.getMaxShutterLife();
        double shutterPercent = (double) shutterLife / maxShutterLife * 100;

        shutterLifeLabel.setText(shutterLife + " / " + maxShutterLife + " \u6b21");
        shutterLifeBar.setMaximum(maxShutterLife);
        shutterLifeBar.setValue(shutterLife);

        if (shutterPercent > 50) {
            shutterLifeBar.setForeground(COLOR_SHUTTER_GOOD);
        } else if (shutterPercent > 25) {
            shutterLifeBar.setForeground(COLOR_SHUTTER_WARNING);
        } else {
            shutterLifeBar.setForeground(COLOR_SHUTTER_DANGER);
        }

        levelLabel.setText("\u7b49\u7ea7 " + player.getLevel());
        int expNeeded = player.getLevel() * 100;
        expLabel.setText("\u7ecf\u9a8c: " + player.getExperience() + " / " + expNeeded);

        apertureLabel.setText(String.format("%.1f", player.getCurrentAperture()));
        focalLabel.setText(String.format("%.0f mm", player.getCurrentFocalLength()));

        keysLabel.setText("\u94a5\u5319\u6570\u91cf: " + player.getKeys());

        updateFiltersPanel(player);
    }

    private void updateFiltersPanel(Player player) {
        filtersPanel.removeAll();

        Map<Filter.FilterType, Integer> filters = player.getFilters();
        
        if (filters.isEmpty()) {
            JLabel noFilters = new JLabel("(\u65e0\u6ee4\u955c)");
            noFilters.setForeground(Color.GRAY);
            noFilters.setFont(FontManager.getFont(Font.ITALIC, 10f));
            filtersPanel.add(noFilters);
        } else {
            for (Map.Entry<Filter.FilterType, Integer> entry : filters.entrySet()) {
                Filter.FilterType type = entry.getKey();
                int count = entry.getValue();

                JPanel filterRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
                filterRow.setOpaque(false);

                JLabel iconLabel = new JLabel(getFilterIcon(type));
                iconLabel.setForeground(getFilterColor(type));
                iconLabel.setFont(FontManager.getFont(Font.BOLD, 12f));

                JLabel nameLabel = new JLabel(type.getName() + " x" + count);
                nameLabel.setForeground(Color.WHITE);
                nameLabel.setFont(FontManager.getFont(Font.PLAIN, 10f));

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
                return "\u25c9";
            case LOW_LIGHT:
                return "\u2600";
            case POLARIZER:
                return "\u25ce";
            case COLOR_CORRECTION:
                return "\u2666";
            case SOFT_FOCUS:
                return "\u25cb";
            default:
                return "\u25cf";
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
