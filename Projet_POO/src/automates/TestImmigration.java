package automates;

import org.junit.Test;
import static org.junit.Assert.*;

public class TestImmigration {

    private Immigration makeGame(int[][] grid, int nStates) {
        return new Immigration(grid, nStates);
    }

    @Test
    public void testNoTransitionWhenLessThan3Neighbors() {
    int[][] grid = {
        {0,1,0},
        {1,0,0},
        {0,0,0}
    };
    Immigration game = makeGame(grid, 3);

    int next = game.etatSuiv(1,1);
    assertEquals(0, next);
}

    @Test
    public void testTransitionWhenAtLeast3Neighbors() {
        int[][] grid = {
            {1,1,1},
            {0,0,0},
            {0,0,0}
        };
        Immigration game = makeGame(grid, 3);

        int next = game.etatSuiv(1,1);
        assertEquals(1, next);
    }

    @Test
    public void testModuloTransition() {
        int[][] grid = {
            {0,0,0},
            {0,2,0},
            {2,2,2}
        };
        Immigration game = makeGame(grid, 3);

        int next = game.etatSuiv(1,1);
        assertEquals(0, next);  // 2 → 0 mod 3
    }

    @Test
    public void testWrapping() {
        int[][] grid = {
            {1,0,0},
            {0,0,0},
            {0,0,1}
        };
        Immigration game = makeGame(grid, 2);

        int next = game.etatSuiv(0,0);
        assertEquals(0, next);
    }

    @Test
    public void testGetColorDifferentStates() {
        int[][] grid = { {0} };
        Immigration game = makeGame(grid, 4);

        assertNotEquals(game.getColor(0), game.getColor(1));
    }
}
