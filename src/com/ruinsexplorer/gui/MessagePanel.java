package com.ruinsexplorer.gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MessagePanel extends JPanel {
    private JTextArea messageArea;
    private List<String> messages;
    private static final int MAX_MESSAGES = 50;

    public MessagePanel() {
        messages = new ArrayList<>();
        initializeUI();
        addMessage("欢迎来到废墟探险摄影！使用方向键或WASD移动。");
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(680, 80));
        setBackground(new Color(30, 30, 30));
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100)),
            "游戏日志",
            0, 0,
            new Font("Arial", Font.BOLD, 12),
            Color.WHITE
        ));

        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setBackground(new Color(20, 20, 20));
        messageArea.setForeground(new Color(200, 200, 200));
        messageArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JScrollPane scrollPane = new JScrollPane(messageArea);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        add(scrollPane, BorderLayout.CENTER);
    }

    public void addMessage(String message) {
        messages.add(message);
        
        while (messages.size() > MAX_MESSAGES) {
            messages.remove(0);
        }
        
        updateMessages();
    }

    public void addImportantMessage(String message) {
        addMessage("★ " + message);
    }

    public void addCombatMessage(String message) {
        addMessage("⚔ " + message);
    }

    public void addItemMessage(String message) {
        addMessage("◇ " + message);
    }

    public void updateMessages() {
        StringBuilder sb = new StringBuilder();
        for (String msg : messages) {
            sb.append(msg).append("\n");
        }
        messageArea.setText(sb.toString());
        messageArea.setCaretPosition(messageArea.getDocument().getLength());
    }

    public void clearMessages() {
        messages.clear();
        updateMessages();
    }
}
