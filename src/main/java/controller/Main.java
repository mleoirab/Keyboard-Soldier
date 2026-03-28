package main.java.controller;

import javax.swing.SwingUtilities;
import screens.ScreenManager;

public class Main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScreenManager());
    }
}