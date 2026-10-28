package com.zackbiehl.connectfour.theme;

import java.awt.Color;

public class HanukkahTheme implements ThemeStrategy {
    @Override
    public String getName() {
        return "Hanukkah";
    }

    @Override
    public Color getPlayerOneColor() {
        return Color.BLUE;
    }

    @Override
    public Color getPlayerTwoColor() {
        return Color.WHITE;
    }
}
