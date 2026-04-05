package controller;

import javax.swing.SwingUtilities;


/** Main class to start the application 
 * @author Matthew Horack
*/
public class Main {
    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> new ScreenManager());
    }
    
}