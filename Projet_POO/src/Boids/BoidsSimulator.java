package Boids;

import java.awt.Color;
import java.util.ArrayList;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.Graphics2D;

import gui.GUISimulator;
import gui.Simulable;
import gui.GraphicalElement;

public class BoidsSimulator implements Simulable {

    private ArrayList<Boids> groups;
    private GUISimulator gui;
    private EventManager eventManager; 


    public BoidsSimulator (GUISimulator gui){
        this.gui = gui;
        this.groups = new ArrayList<>();
        this.eventManager = new EventManager(); 

        NormalBoids g1 = new NormalBoids();

        g1.addBoid(new Boid(100,100,1,-2,-1,0,0,0));
        g1.addBoid(new Boid(130,120,1,1,2,0,0,0));
        g1.addBoid(new Boid(420, 80,  1,  0.7,  0.5, 0, 0, 0));
        g1.addBoid(new Boid(200, 200, 1,  0.8,  0.3, 0, 0, 0));
        g1.addBoid(new Boid(220, 210, 1,  0.4, -0.2, 0, 0, 0));

        BigBoids g2 = new BigBoids();
        g2.addBoid(new Boid(210, 230, 1, -0.3,  0.5, 0, 0, 0));
        g2.addBoid(new Boid(230, 240, 1, -0.6, -0.1, 0, 0, 0));
        g2.addBoid(new Boid(240, 220, 1,  0.2, -0.3, 0, 0, 0));
        g2.addBoid(new Boid(90,150,1,2,1,0,0,0));
        
        g1.setPredators(g2);

        groups.add(g1);
        groups.add(g2);
    

        
       
        this.eventManager.addEvent(new BoidsUpdateEvent(1, g1, this ,this.eventManager, NormalBoids.step));
        this.eventManager.addEvent(new BoidsUpdateEvent(1, g2, this, this.eventManager, BigBoids.step));

        drawBoids();
    }

    @Override
    public void next() {
        this.eventManager.next();
    }

    @Override
    public void restart() {
        for (Boids g : groups){
            g.reInit();
        }
        
        this.eventManager.restart();
        
        Boids g1 = groups.get(0);
        Boids g2 = groups.get(1);

        

        this.eventManager.addEvent(new BoidsUpdateEvent(1, g1, this , this.eventManager, NormalBoids.step));
        this.eventManager.addEvent(new BoidsUpdateEvent(1, g2, this , this.eventManager, BigBoids.step));


        this.drawBoids();
    }
    
    public void updateBoidsModel(){
        for(Boids g :groups){
        g.update(); 
        }
    }

    public void drawBoids(){
        gui.reset();
        for (Boids group : groups){
            Color color ;
            int hauteur ;
            int base ; 
        
            if(group instanceof BigBoids){
                color = BigBoids.color ;
                hauteur = BigBoids.hauteur;
                base = BigBoids.base;
            }
            else {
                color = NormalBoids.color ;
                hauteur = NormalBoids.hauteur;
                base = NormalBoids.base;
            }
        
            double[] X_base = {hauteur, -hauteur, -hauteur};
            double[] Y_base = {0, -base/2, base/2};
            
            for(Boid bo : group.getBoids()) {
                Point p = bo.getPoint();
                double angle = bo.getAngle();
                
                int[] xPoints = new int[3];
                int[] yPoints = new int[3];
                
                for (int i=0; i<3; i++) {
                    
                    double x_rotated = X_base[i] * Math.cos(angle) - Y_base[i] * Math.sin(angle);
                    double y_rotated = X_base[i] * Math.sin(angle) + Y_base[i] * Math.cos(angle);
                    
                    xPoints[i] = (int) Math.round(p.x + x_rotated);
                    yPoints[i] = (int) Math.round(p.y + y_rotated);
                }
                
                gui.addGraphicalElement(new TriangleShape(xPoints, yPoints, color));
            }
        }
    }

class TriangleShape implements GraphicalElement { 

    private Polygon polygon;
    private Color color;

    public TriangleShape (int[] xPoints, int[] yPoints, Color color) {
        this.polygon = new Polygon(xPoints, yPoints, 3);
        this.color = color;
    }

    @Override
    public void paint(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.fillPolygon(polygon);
    }
}

}