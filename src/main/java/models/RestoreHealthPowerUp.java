package models;

import interfaces.PowerUp;
import controller.GameEngine;
import controller.SoundManager;
/**
 * Powerup implementation that restores a given amount of health to the player.
 * @author Declan Hallam
 * @version 1.0
 */
public class RestoreHealthPowerUp implements PowerUp{
    private String name;
    private int pointsCost;
    private int powerUpID;
    private GameEngine gameEngine;
    private int replenishAmount;

    /** Initializes a new ClearZombiePowerUp instance
     * @param name The name given to the powerup
     * @param cost The cost of the powerup in the store
     * @param amount The amount of health to recover on use
     * @param gameEngine The engine responsible for controlling the game.
     */
    public RestoreHealthPowerUp(String name, int cost, int amount, GameEngine gameEngine){
        this.name = name;
        this.pointsCost = cost;
        this.replenishAmount = amount;
        this.gameEngine = gameEngine;
    }
    /** Activates the effect of the powerup
     * In this case, restores health
     */
    public void activate(){
        SoundManager.playSound("life.wav");
        gameEngine.setHp(gameEngine.getHp() + replenishAmount);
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

    /** Gets the health restored of the powerup
     * @return The health restored of the powerup
     */
    public int getReplenishAmount(){
        return replenishAmount;
    }
}
