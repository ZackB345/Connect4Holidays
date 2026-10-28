package com.zackbiehl.connectfour.theme;

import java.awt.Color;

public class ChristmasTheme implements ThemeStrategy {
    @Override
    public String getName() {
        return "Christmas";
    }

    @Override
    public Color getPlayerOneColor() {
        return Color.RED;
    }

    @Override
    public Color getPlayerTwoColor() {
        return Color.GREEN;
    }
}
