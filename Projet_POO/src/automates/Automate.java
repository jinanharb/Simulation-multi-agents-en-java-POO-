package automates;
import java.awt.Color;

public interface Automate{
    void evolve();
    void restart();
    void genSuiv();

    int getEtat(int l, int c);
    int getLign();
    int getCol();
    Color getColor (int etat);
}