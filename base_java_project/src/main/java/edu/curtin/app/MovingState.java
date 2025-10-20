package edu.curtin.app;



public class MovingState implements ProbeState
{
    private double destLat;
    private double destLong;

    public MovingState(double destLat, double destLong)
    {
        this.destLat = destLat;
        this.destLong = destLong;
    }

    @Override
    public void performAction(Probe probe)
    {
        double maxDelta = probe.getType().equals("ROVER") ? 0.004 : 0.018;
        double dLat = destLat - probe.getCurrentLat();
        double dLong = destLong - probe.getCurrentLong();

        double moveLat = Math.max(-maxDelta, Math.min(maxDelta, dLat));
        double moveLong = Math.max(-maxDelta, Math.min(maxDelta, dLong));

        probe.setCurrentLat(probe.getCurrentLat() + moveLat);
        probe.setCurrentLong(probe.getCurrentLong() + moveLong);

        probe.addHistory(String.format("Moved +%.6f +%.6f", moveLat, moveLong));
        probe.notifyObservers("Moved");

        if(Math.abs(destLat - probe.getCurrentLat()) < 0.00001 &&
           Math.abs(destLong - probe.getCurrentLong()) < 0.00001)
        {
            probe.setState(new LowPowerState());
        }
    }

    @Override
    public void enterState(Probe probe)
    {
        probe.addHistory(String.format("Starting MOVE to %.6f %.6f", destLat, destLong));
    }

    @Override
    public void exitState(Probe probe) { }

    @Override
    public String getName() { return "MOVING"; }
}

