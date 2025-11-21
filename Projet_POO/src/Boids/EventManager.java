package Boids;

import java.util.PriorityQueue;

public class EventManager {

    private PriorityQueue<Event> agenda;
    private long currentDate;

    public EventManager() {
        this.agenda = new PriorityQueue<>();
        this.currentDate = 0;
    }

    public void addEvent(Event e) {
        this.agenda.add(e);
    }

    public boolean isFinished() {
        return this.agenda.isEmpty();
    }

    public void restart() {
        this.currentDate = 0;
        this.agenda.clear();
    }

    public void next() {
        this.currentDate++;
        System.out.println("Next... Current date: " + this.currentDate);

        while (!this.agenda.isEmpty() && this.agenda.peek().getDate() <= this.currentDate) {
            Event eventToExecute = this.agenda.poll();
            eventToExecute.execute();
        }
    }
}
