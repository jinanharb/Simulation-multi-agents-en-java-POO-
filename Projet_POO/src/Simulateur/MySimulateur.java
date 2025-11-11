import gui.GUISimulator;
import gui.Simulable;
import java.awt.Color;


public class MySimulateur implements Simulable 
{
    private GUISimulator gui;

    public MySimulateur(GUISimulator gui) 
    {
        this.gui = gui;
        restart();
    }

    @Override
    public void next() 
    {
        // update simulation state and redraw
    }

    @Override
    public void restart() 
    {
        // reset simulation and redraw
    }
}
