package simulateur;

import automates.Automate;
import gui.GUISimulator;
import gui.Rectangle;
import gui.Simulable;

import java.awt.Color;

public class AutomateSimulator implements Simulable {
    private final GUISimulator gui;
    private final Automate automate;
    private final int taille;

    public AutomateSimulator(GUISimulator gui, Automate automate, int taille) {
        this.gui = gui;
        this.automate = automate;
        this.taille = taille;
        dessiner();
    }

    private void dessiner() {
        gui.reset();
        int n = automate.getLign();
        int m = automate.getCol();

        for (int l = 0; l < n; l++) {
            for (int c = 0; c < m; c++) {
                int etat = automate.getEtat(l, c);
                Color color = automate.getColor(etat);

                gui.addGraphicalElement(
                    new Rectangle(
                        c * taille + taille / 2,
                        l * taille + taille / 2,
                        color, color,
                        taille
                    )
                );
            }
        }
    }

    @Override
    public void next() {
        automate.evolve();
        dessiner();
    }

    @Override
    public void restart() {
        automate.restart();
        dessiner();
    }
}