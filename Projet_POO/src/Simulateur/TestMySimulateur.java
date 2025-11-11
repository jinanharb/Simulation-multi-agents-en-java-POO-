import gui.GUISimulator;
import java.awt.Color;

public class TestMySimulateur 
{
    public static void main(String[] args) 
    {
        GUISimulator gui = new GUISimulator(500, 500, Color.BLACK);
        MySimulateur sim = new MySimulateur(gui);
        gui.setSimulable(sim);
    }
}

