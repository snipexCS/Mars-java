package edu.curtin.app;

import java.util.*;

public abstract class Probe implements Subject
{
    private String id;
    private String type;
    private double currentLat;
    private double currentLong;
    private ProbeState state;
    private List<String> history = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();

    public Probe(String id, String type, double lat, double lon)
    {
        this.id = id;
        this.type = type;
        this.currentLat = lat;
        this.currentLong = lon;
        this.state = new LowPowerState();
        this.state.enterState(this);
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public double getCurrentLat() { return currentLat; }
    public double getCurrentLong() { return currentLong; }
    public void setCurrentLat(double lat) { this.currentLat = lat; }
    public void setCurrentLong(double lon) { this.currentLong = lon; }

    public void setState(ProbeState newState)
    {
        state.exitState(this);
        this.state = newState;
        state.enterState(this);
    }

    public String getStateName() { return state.getName(); }

    public void performAction() { state.performAction(this); }

    public void addHistory(String entry) { history.add(entry); }
    public List<String> getHistory() { return history; }

    
    @Override
    public void registerObserver(Observer o) { observers.add(o); }
    @Override
    public void removeObserver(Observer o) { observers.remove(o); }
    @Override
    public void notifyObservers(String message)
    {
        for(Observer o : observers) o.update(this, message);
    }

    public abstract void move(double lat, double lon);
    public abstract void measure(Map<String, Integer> measurements);
}

