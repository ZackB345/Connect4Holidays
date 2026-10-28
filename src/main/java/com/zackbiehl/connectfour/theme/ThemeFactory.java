package com.zackbiehl.connectfour.theme;

/**
 * PATTERN: Factory (skeleton, logic to come later).
 *
 * WHERE: theme package. Used by the main menu when the player picks a holiday.
 * HOW: The menu passes a ThemeId to create(), which will return the matching
 * ThemeStrategy. This is the only class that will know the concrete theme classes
 * (ChristmasTheme, HanukkahTheme), so the UI and game only depend on ThemeStrategy.
 */
public class ThemeFactory {
    public ThemeStrategy create(ThemeId id) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}