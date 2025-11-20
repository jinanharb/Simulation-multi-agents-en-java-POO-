package simulateur;

import automates.Immigration;
import gui.GUISimulator;
import java.awt.Color;
import java.util.Random;

public class TestImmigrationSimulator {
    public static void main(String[] args) {
        GUISimulator gui = new GUISimulator(600, 600, Color.BLACK);

        int rows = 30;
        int cols = 30;
        int nStates = 4;

        int[][] grid = new int[rows][cols];
        Random rand = new Random();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = rand.nextInt(nStates); 
            }
        }
        Immigration model = new Immigration(grid, nStates);
        gui.setSimulable(new AutomateSimulator(gui, model, 20));
    }
}
