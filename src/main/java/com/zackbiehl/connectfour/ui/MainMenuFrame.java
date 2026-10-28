package com.zackbiehl.connectfour.ui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;

public final class MainMenuFrame {
    private final JFrame frame;

    public MainMenuFrame() {
        frame = new JFrame("Connect Four: Holiday Edition");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(640, 480);
        frame.setLocationRelativeTo(null);

        JPanel content = new JPanel(new BorderLayout());
        content.add(new JLabel("Main menu will go here", SwingConstants.CENTER), BorderLayout.CENTER);
        frame.setContentPane(content);
    }

    public void display() {
        frame.setVisible(true);
    }
}
