package Boids;

import gui.GUISimulator;
import java.awt.Color;

public class TestBoidsSimulator{

    public static void main(String[] args){
        GUISimulator gui = new GUISimulator(500, 500, Color.BLACK);

        BoidsSimulator simulator = new BoidsSimulator(gui);

        gui.setSimulable(simulator);
    
        while(true) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
        }
    }
}
