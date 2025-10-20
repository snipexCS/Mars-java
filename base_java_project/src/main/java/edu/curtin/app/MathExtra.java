package edu.curtin.app;

public class MathExtra
{
    public static double clamp(double value, double min, double max)
    {
        return Math.max(min, Math.min(max, value));
    }
}

