package models;

import interfaces.PowerUp;
import controller.GameEngine;
import controller.SoundManager;
/**
 * Powerup implementation that reduces the remaining time in a level
 * @author Declan Hallam
 * @version 1.0
 */
public class ReduceTimePowerUp implements PowerUp{
    private String name;
    private int pointsCost;
    private int powerUpID;
    private GameEngine gameEngine;
    private int timeReduceSecs;
    
    /** Initializes a new ClearZombiePowerUp instance
     * @param name The name given to the powerup
     * @param cost The cost of the powerup in the store
     * @param reduction The amount of time in seconds to reduce the timer by
     * @param gameEngine The engine responsible for controlling the game.
     */
    public ReduceTimePowerUp(String name, int cost, int reduction, GameEngine gameEngine){
        this.name = name;
        this.pointsCost = cost;
        this.timeReduceSecs = reduction;
        this.gameEngine = gameEngine;
    }

    /** Activates the effect of the powerup
     * In this case, reduces time from the timer
     */
    public void activate(){
        SoundManager.playSound("time.wav");
        gameEngine.reduceLevelTimer(timeReduceSecs);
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

    /** Gets the amount of time the powerup removes
     * @return The amount of time the powerup removes
     */
    public int getReductionAmount(){
        return timeReduceSecs;
    }
}
