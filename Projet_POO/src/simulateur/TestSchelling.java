package simulateur;

import gui.GUISimulator;
import simulateur.AutomateSimulator;
import automates.schelling.SchellingAutomateAdapteur;
import java.awt.Color;

public class TestSchelling {
    public static void main(String[] args) {
        int width = 50;
        int height = 50;
        int numColors = 3;    
        int threshold = 3;      
        double vacantRate = 0.2; 
        int cellSize = 10;      
        GUISimulator gui = new GUISimulator(width * cellSize, height * cellSize, 
                                             Color.BLACK);
                                    
        
        SchellingAutomateAdapteur automate = new SchellingAutomateAdapteur(
            width, height, numColors, threshold, vacantRate
        );
        
        new AutomateSimulator(gui, automate, cellSize);
        
        gui.setSimulable(new AutomateSimulator(gui, automate, cellSize));
    }
}