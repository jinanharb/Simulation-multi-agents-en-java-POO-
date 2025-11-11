import gui.GUISimulator;
import java.awt.Color;

public class TestSchelling 
{
    public static void main(String[] args) 
    {
        GUISimulator gui = new GUISimulator(800, 800, Color.WHITE);
        gui.setSimulable(new SchellingSimulator(gui));
    }
}



/* To compile:
    1- cd Projet_POO/src
    2- javac -cp ../lib/gui.jar:. Schelling/*.java
    3- cd Schelling
    4- java -cp ../../lib/gui.jar:. TestSchelling
*/

