package screens;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

/**
 * Shared renderer for prefix-highlighted words.
 * Modified from the word highlighting code in CS2112 typing demo
 * @author Fatima Bala
 * @version 1.0
 */
public final class WordHighlightRenderer {
    /** Color for normal text */
    private static final Color NORMAL_WORD_COLOR = new Color(255, 255, 255);
    /** Color for matched/highlighted text */
    private static final Color HIGHLIGHT_WORD_COLOR = new Color(255, 0, 0); 

    private WordHighlightRenderer() {
    }
    /**
     * Draws a word with the prefix highlighted based on the typed text.
     * @param g2d The Graphics2D object to draw on
     * @param word The full word to be drawn
     * @param x The x-coordinate where the word should be drawn
     * @param y The y-coordinate where the word should be drawn
     * @param typedText The text that the player has typed so far
     */
    public static void drawHighlightedWord(Graphics2D g2d, String word, int x, int y, String typedText) {
        String typed = typedText == null ? "" : typedText;
        int max = Math.min(typed.length(), word.length());
        int matchCount = 0;

        // Count how many characters match in the prefix
        while (matchCount < max && Character.toLowerCase(word.charAt(matchCount)) == Character.toLowerCase(typed.charAt(matchCount))) {
            matchCount++;
        }
        
        //Highlight only the matched prefix and draw the remaining text in normal color
        FontMetrics fm = g2d.getFontMetrics();
        String matched = word.substring(0, matchCount);
        String remaining = word.substring(matchCount);

        if (!matched.isEmpty()) {
            g2d.setColor(HIGHLIGHT_WORD_COLOR);
            g2d.drawString(matched, x, y);
        }

        g2d.setColor(NORMAL_WORD_COLOR);
        g2d.drawString(remaining, x + fm.stringWidth(matched), y);
    }
}
