package Boids;
import java.awt.Color;
import java.util.List;
import java.util.Collections;

public class NormalBoids extends Boids {
    public static final Color color= Color.GREEN ;
    public static final int hauteur = 8 ;
    public static final int base = 5 ;
    public static final int step=1 ;

    private Boids predators;


    public NormalBoids(){
        super();
    }

    public void setPredators(Boids predators){
        this.predators = predators ;
    }

    @Override
    protected double extraForceY (Boid b){
        if (predators.getBoids().isEmpty()) return 0 ;
        double ForceExtraY = 0 ;
        double kAvoid = 800; // intensité de la fuite
        double dSafety  = 80;  // distance de sécurité

        for (Boid p : predators.getBoids()) {

            double dx = b.getX() - p.getX();
            double dy = b.getY() - p.getY();
            double dist2 = dx*dx + dy*dy;

            

            double dist = Math.sqrt(dist2);

            if (dist < dSafety) {
                double coef = kAvoid / dist2;
                ForceExtraY += coef * dx / dist;
            }
        }

    return ForceExtraY;

    }

    @Override
    protected double extraForceX (Boid b){
        if (predators.getBoids().isEmpty()) return 0 ;
        double ForceExtraX = 0 ;
        double kAvoid = 800; 
        double dSafety  = 80; 

        for (Boid p : predators.getBoids()) {

            double dx = b.getX() - p.getX();
            double dy = b.getY() - p.getY();
            double dist2 = dx*dx + dy*dy;

            

            double dist = Math.sqrt(dist2);

            if (dist < dSafety) {
                double coef = kAvoid / dist2;
                ForceExtraX += coef * dx / dist;
            }
        }

    return ForceExtraX;

    }

}




