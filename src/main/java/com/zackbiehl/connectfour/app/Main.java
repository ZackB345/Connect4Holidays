package com.zackbiehl.connectfour.app;

import com.zackbiehl.connectfour.ui.MainMenuFrame;

import javax.swing.SwingUtilities;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenuFrame().display());
    }
}
