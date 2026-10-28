package com.zackbiehl.connectfour.theme;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ThemeStrategyTest {
    @Test
    void themesAreUsedThroughTheSameInterface() {
        List<ThemeStrategy> themes = List.of(new ChristmasTheme(), new HanukkahTheme());

        for (ThemeStrategy theme : themes) {
            assertNotEquals(theme.getPlayerOneColor(), theme.getPlayerTwoColor());
        }
    }

    @Test
    void eachThemeReportsItsOwnName() {
        assertEquals("Christmas", new ChristmasTheme().getName());
        assertEquals("Hanukkah", new HanukkahTheme().getName());
    }
}
