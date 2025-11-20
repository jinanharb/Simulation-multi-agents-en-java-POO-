package automates;
import java.awt.Color;
import java.util.Random;

public class Immigration extends AutomateAbstrait{

    private final int nStates;

    public Immigration(int[][] initGrid, int nStates) {

        super(initGrid);

        if ( nStates < 2 ) {
            throw new IllegalArgumentException("nombre detats doit etre >= 2");
        }

        this.nStates = nStates;
    }

    @Override
    protected int etatSuiv(int l, int c) {
        int currentState = grid[l][c];
        int nextState = (currentState + 1) % nStates;

        int neighborsNextState = countNeighborsWithState(l,c,nextState);

        if (neighborsNextState >= 3) {
            return nextState;
        }
        return currentState;
    }

    private int countNeighborsWithState(int r, int c, int state) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;

                int rr = (r + dr + n) % n;
                int cc = (c + dc + m) % m;

                if (grid[rr][cc] == state) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public Color getColor(int state) {
        float hue = (float) state / nStates;
        return Color.getHSBColor(hue, 1.0f, 1.0f);
    }
}