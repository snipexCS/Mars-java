package edu.curtin.app;


public class LowPowerState implements ProbeState
{
    @Override
    public void performAction(Probe probe) { }

    @Override
    public void enterState(Probe probe)
    {
        probe.addHistory("Entering LOW-POWER mode");
    }

    @Override
    public void exitState(Probe probe) { }

    @Override
    public String getName() { return "LOW-POWER"; }
}

