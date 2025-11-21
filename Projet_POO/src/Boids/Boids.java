package Boids;

import java.util.ArrayList;
import java.lang.Math;

public class Boids {
    private ArrayList<Boid> boidsInitials ;
    private ArrayList<Boid> boids ;

    protected double kc = 0.05 ;
    protected double ka = 0.5 ;
    protected double ks = 3.0 ;
    protected double kw = 2.0 ;
    protected double r = 70.0 ;
    protected double dSep = 20.0 ;
      
    public Boids (){
        boidsInitials = new ArrayList<>() ; 
        boids = new ArrayList<>() ;
    }

    public ArrayList<Boid> getBoids() {
        return boids;
    } 


    public void addBoid (Boid b ) {
        boidsInitials.add(b.clone()) ;
        boids.add(b) ;
    }

    public void reInit(){
        boids.clear() ;
        for (Boid b : boidsInitials){
            boids.add(b.clone());
        }
    }

    public void update(){
        double [] Fx = new double [boids.size()];
        double [] Fy = new double [boids.size()];
        for ( int i=0 ; i< boids.size() ; i++){
            Boid b = boids.get(i) ;
            Fx[i] = ForceX(b) ;
            Fy[i] = ForceY(b) ;

        }
        for ( int i=0 ; i< boids.size() ; i++){
            Boid b = boids.get(i) ;
            b.moveBoid(Fx[i],Fy[i]);
        }
    }

    private double wallForceX (Boid b ) {
        double x=b.getX();
        double fx = 0 ;
        double minX = 5.0 ;
        double maxX = 495.0 ;

        if (x<minX + 60){
            fx = fx + kw * (60 + minX -x) ;
        }
        
        ;
        if (x>maxX-60){
            fx = fx - kw * (x- (maxX - 60)) ;
        }
        return fx ;
    }

    private double wallForceY (Boid b ) {
        double y=b.getY();
        double fy = 0.0 ;
        double minY = 5.0 ;
        double maxY = 495.0 ;

        if (y<minY + 60){
            fy = fy + kw * (60 + minY -y) ;
        }
        
        ;
        if (y>maxY-60){
            fy = fy - kw * (y- (maxY - 60)) ;
        }

        return fy ;
    }

    protected double extraForceX(Boid b){
        return 0 ;
    }

    protected double extraForceY(Boid b){
        return 0 ;
    }

    private double ForceX (Boid b ) {
        double ForceCohX = 0.0 ;
        double ForceAliX = 0.0 ;
        double ForceSepX =  0.0 ;
        double ForceWallX = 0.0 ;
        double ForceExtraX = 0.0 ;

        ArrayList<Boid> boidsVoisins = new ArrayList<>() ;
        for (Boid B : boids){
            if (B==b) continue ;
            double d = Math.sqrt((b.getX() - B.getX())*(b.getX() - B.getX())  + (b.getY() - B.getY())*(b.getY() - B.getY())) ;
            if ((d-r < 0) && (d>0) && (inVision(b,B))) {
                boidsVoisins.add(B);
            }
            if ((d-dSep < 0) && (d>0) ) {
                double denom = Math.pow(d,2) ;
                ForceSepX = ForceSepX + (((b.getX() - B.getX()) / denom)) ;
            }
        }
        double MoyenneX = 0.0;
        double VMoyenneX = 0.0 ;
        if (!boidsVoisins.isEmpty()){
            for (Boid B : boidsVoisins){
                MoyenneX = MoyenneX + B.getX() ;
                VMoyenneX= VMoyenneX + B.getVx() ; 
            }

            VMoyenneX = VMoyenneX / boidsVoisins.size() ;
            MoyenneX = MoyenneX / boidsVoisins.size() ;
        
            ForceCohX = kc * (MoyenneX - b.getX()) ;
            ForceAliX = ka * (VMoyenneX - b.getVx()) ;
            
        }
        ForceSepX = ks * ForceSepX ;
        ForceWallX = wallForceX(b) ;
        ForceExtraX = extraForceX(b) ;
        return ( ForceSepX + ForceCohX + ForceAliX +ForceWallX + ForceExtraX) ;
    }

    private double ForceY (Boid b ) {
        double ForceCohY = 0.0;
        double ForceAliY = 0.0 ;
        double ForceSepY = 0.0 ;
        double ForceWallY = 0.0 ;
        double ForceExtraY = 0.0 ;


        ArrayList<Boid> boidsVoisins = new ArrayList<>() ;
        for (Boid B : boids){
            if (B==b) continue ;
            double d = Math.sqrt((b.getX()- B.getX())*(b.getX() - B.getX()) + (b.getY() - B.getY())*(b.getY() - B.getY())) ;
            if ((d-r < 0) && (d>0)&& (inVision(b,B))) {
                boidsVoisins.add(B);
            }
            if ((d-dSep < 0) && (d>0)) {
                double denom = Math.pow(d,2) ;
                ForceSepY = ForceSepY  + (((b.getY() - B.getY()) / denom));
            }
        }
        double MoyenneY = 0.0;
        double VMoyenneY = 0.0  ;
        if (!boidsVoisins.isEmpty()){
            for (Boid B : boidsVoisins){
                MoyenneY = MoyenneY + B.getY() ;
                VMoyenneY= VMoyenneY + B.getVy() ;  
            }
            MoyenneY = MoyenneY / boidsVoisins.size() ;
            VMoyenneY = VMoyenneY / boidsVoisins.size() ;
        
        ForceCohY = kc * (MoyenneY - b.getY()) ;
        ForceAliY = ka * (VMoyenneY - b.getVy()) ;
        }

        ForceSepY = ks * ForceSepY ;
        ForceWallY = wallForceY(b) ;
        ForceExtraY = extraForceY(b) ;
        return ( ForceSepY + ForceCohY + ForceAliY + ForceWallY + ForceExtraY ) ;
    }


    private boolean inVision ( Boid c , Boid v) {
        double vtocX = v.getX()-c.getX() ; 
        double vtocY = v.getY()-c.getY() ; 

        double anglevtoc = Math.atan2(vtocY,vtocX) ;
        double angleVitesse = c.getAngle() ;
        double diff = angleVitesse - anglevtoc ;

        while ( diff <= -Math.toRadians(180)) {
            diff = diff + 2*Math.toRadians(180);
        }

        while ( diff > Math.toRadians(180)) {
            diff = diff - 2*Math.toRadians(180);
        }

        return ( Math.abs(diff) < Math.toRadians(150)) ;     
    }
}
