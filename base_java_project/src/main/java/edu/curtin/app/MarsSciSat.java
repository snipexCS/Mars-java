package edu.curtin.app;


import java.io.*;
import java.util.*;

public class MarsSciSat implements Observer
{
    private List<Probe> probes = new ArrayList<>();
    private PrintWriter diagnostics;

    public MarsSciSat() throws IOException
    {
        diagnostics = new PrintWriter(new FileWriter("diagnostic.txt", true), true);
    }

    public void addProbe(Probe p)
    {
        probes.add(p);
        p.registerObserver(this);
    }

    public void update(Probe probe, String message)
    {
        
        diagnostics.println("SOL UPDATE: " + probe.getId() + " " + probe.getStateName() + " - " + message);
    }

    public void processMessage(String msg)
    {
        if(msg == null || msg.isEmpty()) return;

        try
        {
            msg = msg.trim().toLowerCase();
            String[] parts = msg.split("\\s+");
            if(parts.length < 2) throw new IllegalArgumentException("Invalid message");

            String id = parts[0];
            Probe target = probes.stream().filter(p -> p.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
            if(target == null) throw new IllegalArgumentException("Unknown probe: " + id);

            switch(parts[1])
            {
                case "move":
                    double lat = Double.parseDouble(parts[2]);
                    double lon = Double.parseDouble(parts[3]);
                    target.move(lat, lon);
                    break;

                case "measure":
                    Map<String, Integer> measurements = new HashMap<>();
                    measurements.put(parts[2], Integer.parseInt(parts[3]));
                    target.measure(measurements);
                    break;

                case "status":
                    System.out.printf("TO EARTH: %s at %.6f %.6f, %s%n",
                        target.getId().toUpperCase(), target.getCurrentLat(),
                        target.getCurrentLong(), target.getStateName());
                    break;

                case "history":
                    System.out.printf("TO EARTH: %s ACTIVITIES:%n", target.getId().toUpperCase());
                    int sol = 1;
                    for(String h : target.getHistory())
                    {
                        System.out.printf("SOL %d: %s%n", sol++, h);
                    }
                    break;

                case "at": 
                    break;

                default:
                    throw new IllegalArgumentException("Unknown command: " + parts[1]);
            }
        }
        catch(Exception e)
        {
            System.out.printf("TO EARTH: MESSAGE ERROR \"%s\"%n", msg);
        }
    }

    public void performSol()
    {
        for(Probe p : probes)
        {
            p.performAction();
            diagnostics.printf("%s at %.6f %.6f, %s%n",
                p.getId().toUpperCase(), p.getCurrentLat(),
                p.getCurrentLong(), p.getStateName());
        }
    }

    public void close() { diagnostics.close(); }
}

