package Boids;
import java.awt.Color;

public class BigBoids extends Boids {

    public static final Color color = Color.RED ;
    public static final int hauteur = 16 ;
    public static final int base = 10 ;
    public static final int step =4 ;

    public BigBoids() {
        super();
        this.kc=0.01; /* Rapport de 5 par rapprt aux NormalBoids */
        this.ka=0.1;
        this.ks=0.6;
        this.kw=0.4;
        this.r=50;

    }

}
