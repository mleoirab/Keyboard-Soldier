package models;

import interfaces.PowerUp;
import controller.GameEngine;
import controller.SoundManager;
/**
 * Powerup implementation that clears all active zombies on screen.
 * @author Declan Hallam
 * @version 1.0
 */
public class ClearZombiePowerUp implements PowerUp{
    private String name;
    private int pointsCost;
    private int powerUpID;
    private GameEngine gameEngine;

    /** Initializes a new ClearZombiePowerUp instance
     * @param name The name given to the powerup
     * @param cost The cost of the powerup in the store
     * @param gameEngine The engine responsible for controlling the game.
     */
    public ClearZombiePowerUp(String name, int cost, GameEngine gameEngine){
        this.name = name;
        this.pointsCost = cost;
        this.gameEngine = gameEngine;
    }

    /** Activates the effect of the powerup
     * In this case, clears all the zombies
     */
    public void activate(){
        SoundManager.playSound("kill zombie.wav");
        gameEngine.clearZombies();
    }

    /** Gets the name of the powerup
     * @return The name of the powerup
     */
    public String getName(){
        return name;
    }

    /** Gets the cost of the powerup
     * @return The cost of the powerup
     */
    public int getCost(){
        return pointsCost;
    }
}
