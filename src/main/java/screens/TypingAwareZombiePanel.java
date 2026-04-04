package screens;

/**
 * Interface to allow communication between the PlayerScreenFrame and the ZombiePanel classes.
 * @author Fatima Bala
 * @version 1.0
 * @see PlayerScreenFrame
 * @see ZombiePanelLevel1, ZombiePanelLevel2, ZombiePanelLevel3, ZombiePanelLevel4, ZombiePanelLevel5
 */
public interface TypingAwareZombiePanel {
    void setCurrentTypedText(String text);
    void removeZombieByWord(String word);
    void clearAllZombies();
}
