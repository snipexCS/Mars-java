package edu.curtin.app;

import java.util.*;

public class MeasuringState implements ProbeState
{
    private Map<String, Integer> measurements;

    public MeasuringState(Map<String, Integer> measurements)
    {
        this.measurements = new HashMap<>(measurements);
    }

    @Override
    public void performAction(Probe probe)
    {
        for(String type : measurements.keySet())
        {
            double value = Math.random();
            probe.addHistory(String.format("%s=%.4f", type.toUpperCase(), value));
        }

        Iterator<Map.Entry<String, Integer>> it = measurements.entrySet().iterator();
        while(it.hasNext())
        {
            Map.Entry<String, Integer> e = it.next();
            e.setValue(e.getValue() - 1);
            if(e.getValue() <= 0) it.remove();
        }

        probe.notifyObservers("Measured");

        if(measurements.isEmpty()) probe.setState(new LowPowerState());
    }

    @Override
    public void enterState(Probe probe)
    {
        probe.addHistory("Starting MEASUREMENT " + measurements.keySet());
    }

    @Override
    public void exitState(Probe probe) { }

    @Override
    public String getName() { return "MEASURING"; }
}

