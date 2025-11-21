package automates;

import automates.Conway;

public class TestConway {

    // === Tests ===
    public static void main(String[] args) {
        testBloc();
        testClignotant();
        testRuche();
        testToad();
    }

    // --- Grille Bloc ---
    public static int[][] grilleBloc() {
        return new int[][] {
            {0, 0, 0, 0},
            {0, 1, 1, 0},
            {0, 1, 1, 0},
            {0, 0, 0, 0}
        };
    }

    public static void testBloc() {
        System.out.println("===== Test Bloc =====");

        Conway c = new Conway(4, 4);
        c.grid = grilleBloc(); // on injecte le motif
        System.out.println("Initial:");
        System.out.println(c);

        c.genSuiv();
        System.out.println("Après évolution:");
        System.out.println(c);
    }

    // --- Grille Clignotant ---
    public static int[][] grilleClignotantPhase1() {
        return new int[][] {
            {0,0,0,0,0},
            {0,1,1,1,0},
            {0,0,0,0,0},
            {0,0,0,0,0},
            {0,0,0,0,0}
        };
    }

    public static void testClignotant() {
        System.out.println("===== Test Clignotant =====");

        Conway c = new Conway(5, 5);
        c.grid = grilleClignotantPhase1();

        System.out.println("Phase 1:");
        System.out.println(c);

        c.genSuiv();
        System.out.println("Phase 2:");
        System.out.println(c);
    }

    // --- Grille Ruche ---
    public static int[][] grilleRuche() {
        return new int[][] {
            {0,0,0,0,0,0},
            {0,0,1,1,0,0},
            {0,1,0,0,1,0},
            {0,0,1,1,0,0},
            {0,0,0,0,0,0}
        };
    }
    public static void testRuche() {
        System.out.println("===== Test Ruche =====");

        Conway c = new Conway(6, 6);
        c.grid = grilleRuche();

        System.out.println("Initial:");
        System.out.println(c);

        c.genSuiv();
        System.out.println("Après évolution:");
        System.out.println(c);

    }

    // --- Grille Toad ---
    public static int[][] grilleToadPhase1() {
        return new int[][] {
            {0,0,0,0,0},
            {0,0,0,0,0},
            {0,1,1,1,0},
            {0,1,1,1,0},
            {0,0,0,0,0}
        };
    }
    public static void testToad() {
        System.out.println("===== Test Toad =====");

        Conway c = new Conway(5, 5);
        c.grid = grilleToadPhase1();

        System.out.println("Phase 1:");
        System.out.println(c);

        c.genSuiv();
        System.out.println("Phase 2:");
        System.out.println(c);

    }

}