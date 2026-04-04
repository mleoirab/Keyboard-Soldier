package controller;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import screens.PlayThisLevelFrame;
import screens.PlayerScreenFrame;
import models.*;

public class Main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScreenManager());
        //JLabel label = new JLabel("Keyboard Warrior");


        //the following is to quick acess level 1 the actual game starting is above
        //ScreenManager app = new ScreenManager();
        //Player player = new Player("username", "password", "ID");
        //SwingUtilities.invokeLater(() -> new PlayThisLevelFrame(1, app, player));
    }
}