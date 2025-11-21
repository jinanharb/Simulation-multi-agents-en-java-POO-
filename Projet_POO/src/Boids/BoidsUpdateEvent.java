package Boids;

import gui.GUISimulator;
import java.lang.Override;

public class BoidsUpdateEvent extends Event {

    private Boids group ;
    private BoidsSimulator boidsSim;
    private EventManager manager;
    private int step;

    public BoidsUpdateEvent(long date, Boids group, BoidsSimulator boidsSim, EventManager manager, int step) {
        super(date);
        this.group=group ;
        this.boidsSim = boidsSim;
        this.manager = manager;
        this.step = step;
    }

    @Override
    public void execute() {
        this.group.update();
        this.boidsSim.drawBoids();

        long nextDate = this.getDate() + this.step;
        Event nextEvent = new BoidsUpdateEvent(nextDate, this.group ,this.boidsSim, this.manager, this.step);
        this.manager.addEvent(nextEvent);
    }
}
