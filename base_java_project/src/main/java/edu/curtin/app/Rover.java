package edu.curtin.app;

import java.util.*;

public class Rover extends Probe
{
    public Rover(String id, double lat, double lon)
    {
        super(id, "ROVER", lat, lon);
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

