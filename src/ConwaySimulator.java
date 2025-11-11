import gui.GUISimulator;
import gui.Rectangle;
import gui.Simulable;
import java.awt.Color;

public class ConwaySimulator implements Simulable{
    private Conway jeu;
    private GUISimulator gui;
    private int n, m; 
    private int [][] init; 

    public ConwaySimulator (GUISimulator gui, int n, int m){
        this.gui = gui;
        this.n = n;
        this.m = m;
        this.jeu = new Conway(n,m); 
        //copie permanente qui va nous servir quand on va mettre Debut (restart())
        int[][] grille = jeu.getConway();
        init = new int [n][m];
        for (int i=0; i<n; i++){
            for (int j=0; j<m ; j++){
                init[i][j] = grille [i][j];
            }
        }
        dessinerGrille();
    }

    private void dessinerGrille(){
        gui.reset();
        int[][] grille = jeu.getConway();
        int taille = 20; //chaque cellule occupe un carré de 20 pixels par 20 pixels
        for (int i=0; i<n; i++){
            for (int j=0; j<m ; j++){
                Color color;
                if (grille[i][j]==1){
                    color = Color.WHITE;
                } else{
                    color = Color.BLACK;
                }
                gui.addGraphicalElement(
                    new Rectangle (j*taille, i*taille, color, color, taille) //crée un nouvel elt carré
                );
            }
        }    
    }
    @Override
    public void next(){
        jeu.evoluer();
        dessinerGrille();

    }
    @Override
    public void restart(){
        int[][] grille = jeu.getConway();
        for (int i=0; i<n; i++){
            for (int j=0; j<m ; j++){
                    grille[i][j]=init[i][j];
            }
        }
        dessinerGrille();
    }
}