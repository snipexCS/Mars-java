package edu.curtin.app;


public interface ProbeState
{
    void performAction(Probe probe);
    void enterState(Probe probe);
    void exitState(Probe probe);
    String getName();
}

