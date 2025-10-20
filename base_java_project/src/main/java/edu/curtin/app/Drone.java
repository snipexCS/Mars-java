package edu.curtin.app;


import java.util.*;

public class Drone extends Probe
{
    public Drone(String id, double lat, double lon)
    {
        super(id, "DRONE", lat, lon);
    }

    @Override
    public void move(double lat, double lon)
    {
        setState(new MovingState(lat, lon));
    }

    @Override
    public void measure(Map<String, Integer> measurements)
    {
        setState(new MeasuringState(measurements));
    }
}

