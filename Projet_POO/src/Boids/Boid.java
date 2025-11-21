package Boids;

import java.awt.Point;
import java.lang.Math;

public class Boid {

    private Point boid ;
    private double px;
    private double py;
    private int m ;
    private double Vx ;
    private double Vy ;
    private double Ax ;
    private double Ay ;
    private double F ;

    private static final double maxForce = 0.5 ;
    private static final double maxV= 4 ;

    public Boid (int x , int y , int m, double Vx , double Vy , double Ax , double Ay , double F){
        this.boid = new Point(x,y);
        this.m = m ;
        this.px = x ;
        this.py = y ;
        this.Vx = Vx ;
        this.Vy = Vy ;
        this.Ax = Ax ;
        this.Ay = Ay ;
        this.F = F ;
    }
    public Point getPoint() {
        return boid ;
    }
    public double getX() {
        return px ;
    }

    public double getY() {
        return py ;
    }
    public double getVx() {
        return Vx ;
    }

    public double getVy() {
        return Vy ;
    }

    public Boid clone () {
        return ( new Boid(boid.x,boid.y ,m , Vx , Vy , Ax , Ay , F)) ;
    }

    public void moveBoid (double Fx , double Fy) {
        double forceValue= Math.sqrt(Fx * Fx + Fy * Fy);
        if ( (forceValue > maxForce )) {
            double scale= maxForce / forceValue ;
            Fx = Fx * scale;
            Fy = Fy * scale ;
        }
        this.Ax = Fx / this.m ;
        this.Ay = Fy / this.m ;
        this.Vx = this.Vx + this.Ax ;
        this.Vy = this.Vy + this.Ay ;
        
        double Vitesse = Math.sqrt(this.Vx * this.Vx + this.Vy*this.Vy);
        if (Vitesse > maxV) {
            double scale = maxV / Vitesse ;
            this.Vx = this.Vx * scale ;
            this.Vy = this.Vy * scale ;
        }

        this.px= this.px + this.Vx ;
        this.py= this.py +this.Vy ;

        if (this.px < 0 ) {
            this.px = 0 ;
            
        } else if (this.px > 500){
            this.px = 500;
            
        }

        if (this.py < 0 ) {
            this.py = 0 ;
            
        } else if (this.py > 500){
            this.py = 500;
            
        }
        
        boid.setLocation((int)Math.round(this.px),(int)Math.round(this.py));
    }

    public double getAngle(){
        return Math.atan2(Vy,Vx) ;
    }
}
