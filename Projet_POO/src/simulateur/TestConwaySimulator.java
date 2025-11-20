package simulateur;
import automates.Conway;
import gui.GUISimulator;
import java.awt.Color;

public class TestConwaySimulator {
    public static void main(String[] args) {
        GUISimulator gui = new GUISimulator(600, 600, Color.BLACK);
        Conway model = new Conway (30,30);
        gui.setSimulable(new AutomateSimulator(gui, model, 20));
    }
}