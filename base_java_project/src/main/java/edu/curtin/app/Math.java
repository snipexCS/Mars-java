package edu.curtin.app;

public class Math
{
    public static double clamp(double value, double min, double max)
    {
        return java.lang.Math.max(min, java.lang.Math.min(max, value));
    }

    
    public static double random() { return java.lang.Math.random(); }
    public static double max(double a, double b) { return java.lang.Math.max(a, b); }
    public static double min(double a, double b) { return java.lang.Math.min(a, b); }
    public static double abs(double a) { return java.lang.Math.abs(a); }
    public static double sqrt(double a) { return java.lang.Math.sqrt(a); }
    
}

