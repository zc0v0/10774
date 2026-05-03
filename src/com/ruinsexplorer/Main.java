package com.ruinsexplorer;

import com.ruinsexplorer.game.GameEngine;
import com.ruinsexplorer.gui.FontManager;
import com.ruinsexplorer.gui.GameWindow;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        System.setProperty("sun.stdout.encoding", "UTF-8");
        System.setProperty("sun.stderr.encoding", "UTF-8");
        System.setProperty("sun.jnu.encoding", "UTF-8");
        
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8.name()));
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8.name()));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        Font defaultFont = FontManager.getDefaultFont();
        Font titleFont = FontManager.getTitleFont();
        
        UIManager.put("Button.font", defaultFont);
        UIManager.put("Label.font", defaultFont);
        UIManager.put("TextField.font", defaultFont);
        UIManager.put("TextArea.font", defaultFont);
        UIManager.put("TextPane.font", defaultFont);
        UIManager.put("EditorPane.font", defaultFont);
        UIManager.put("ComboBox.font", defaultFont);
        UIManager.put("List.font", defaultFont);
        UIManager.put("Table.font", defaultFont);
        UIManager.put("TableHeader.font", defaultFont);
        UIManager.put("CheckBox.font", defaultFont);
        UIManager.put("RadioButton.font", defaultFont);
        UIManager.put("ToggleButton.font", defaultFont);
        UIManager.put("ProgressBar.font", defaultFont);
        UIManager.put("Tree.font", defaultFont);
        UIManager.put("TitledBorder.font", titleFont);
        UIManager.put("OptionPane.font", defaultFont);
        UIManager.put("OptionPane.messageFont", defaultFont);
        UIManager.put("OptionPane.buttonFont", defaultFont);
        UIManager.put("Panel.font", defaultFont);
        UIManager.put("ScrollPane.font", defaultFont);
        UIManager.put("Viewport.font", defaultFont);
        UIManager.put("ToolBar.font", defaultFont);
        UIManager.put("MenuItem.font", defaultFont);
        UIManager.put("Menu.font", defaultFont);
        UIManager.put("MenuBar.font", defaultFont);
        UIManager.put("PopupMenu.font", defaultFont);
        UIManager.put("CheckBoxMenuItem.font", defaultFont);
        UIManager.put("RadioButtonMenuItem.font", defaultFont);
        UIManager.put("Spinner.font", defaultFont);
        UIManager.put("ColorChooser.font", defaultFont);
        UIManager.put("TabbedPane.font", defaultFont);

        UIManager.put("FileChooser.font", defaultFont);
        UIManager.put("FileChooser.openButtonText", "打开");
        UIManager.put("FileChooser.saveButtonText", "保存");
        UIManager.put("FileChooser.cancelButtonText", "取消");
        UIManager.put("FileChooser.lookInLabelText", "查找范围:");
        UIManager.put("FileChooser.fileNameLabelText", "文件名:");
        UIManager.put("FileChooser.filesOfTypeLabelText", "文件类型:");
        UIManager.put("FileChooser.upFolderToolTipText", "向上一级");
        UIManager.put("FileChooser.homeFolderToolTipText", "桌面");
        UIManager.put("FileChooser.newFolderToolTipText", "新建文件夹");
        UIManager.put("FileChooser.listViewButtonToolTipText", "列表");
        UIManager.put("FileChooser.detailsViewButtonToolTipText", "详细信息");

        SwingUtilities.invokeLater(() -> {
            showSplashScreen();
        });
    }

    private static void showSplashScreen() {
        JWindow splashWindow = new JWindow();
        JPanel content = new JPanel();
        content.setLayout(new BorderLayout());
        content.setBackground(new Color(30, 30, 30));
        content.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));

        JLabel titleLabel = new JLabel("\u5e9f\u589f\u63a2\u9669\u6444\u5f71", JLabel.CENTER);
        titleLabel.setFont(FontManager.getFont(Font.BOLD, 36f));
        titleLabel.setForeground(new Color(0, 191, 255));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 10, 0));

        JLabel subtitleLabel = new JLabel("\u5feb\u95e8\u5bff\u547d\u5c31\u662f\u4f60\u7684\u751f\u547d", JLabel.CENTER);
        subtitleLabel.setFont(FontManager.getFont(Font.ITALIC, 16f));
        subtitleLabel.setForeground(new Color(200, 200, 200));
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        String description = "<html><div style='text-align: center; width: 400px; font-family: " + 
            FontManager.getDefaultFont().getFontName() + ";'>" +
            "\u4f7f\u7528\u5149\u5708\u548c\u7126\u6bb5\u53bb\u4e2d\u548c\u6781\u7aef\u5149\u7167\u602a\u7269<br/>" +
            "\u62fe\u53d6\u6ee4\u955c\u955c\u7247\u7a7f\u900f\u5149\u6c61\u67d3\u5c4f\u969c<br/>" +
            "\u7cbe\u6253\u7ec6\u7b97\u6bcf\u4e00\u6b21\u5feb\u95e8\u6d88\u8017" +
            "</div></html>";
        JLabel descriptionLabel = new JLabel(description, JLabel.CENTER);
        descriptionLabel.setFont(FontManager.getDefaultFont());
        descriptionLabel.setForeground(new Color(150, 150, 150));
        descriptionLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 30, 20));

        JButton startButton = new JButton("\u5f00\u59cb\u63a2\u9669");
        startButton.setFont(FontManager.getFont(Font.BOLD, 16f));
        startButton.setBackground(new Color(0, 150, 200));
        startButton.setForeground(Color.WHITE);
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
