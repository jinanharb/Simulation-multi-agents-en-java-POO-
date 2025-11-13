import gui.GUISimulator;
import java.awt.Color;

public class TestConwaySimulator {
    public static void main(String[] args) {
        GUISimulator gui = new GUISimulator(400, 400, Color.BLACK);
        gui.setSimulable(new ConwaySimulator(gui, 15, 15));
    }
}