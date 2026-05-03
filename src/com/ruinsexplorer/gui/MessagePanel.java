package com.ruinsexplorer.gui;

import javax.swing.*;
import javax.swing.border.Border;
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
        addMessage("\u6b22\u8fce\u6765\u5230\u5e9f\u589f\u63a2\u9669\u6444\u5f71\uff01\u4f7f\u7528\u65b9\u5411\u952e\u6216WASD\u79fb\u52a8\u3002");
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(680, 80));
        setBackground(new Color(30, 30, 30));
        
        Border border = BorderFactory.createLineBorder(new Color(100, 100, 100));
        Border titledBorder = BorderFactory.createTitledBorder(
            border,
            "\u6e38\u620f\u65e5\u5fd7",
            0, 0,
            FontManager.getTitleFont(),
            Color.WHITE
        );
        setBorder(titledBorder);

        messageArea = new JTextArea();
        messageArea.setEditable(false);
        messageArea.setBackground(new Color(20, 20, 20));
        messageArea.setForeground(new Color(200, 200, 200));
        messageArea.setFont(FontManager.getDefaultFont());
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
