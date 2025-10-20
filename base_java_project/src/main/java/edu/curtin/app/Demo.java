package edu.curtin.app;
import java.io.*;
import edu.curtin.app.CommsGenerator;


public class Demo
{
    public static void main(String[] args) throws IOException
    {
        CommsGenerator inp = new CommsGenerator();
        MarsSciSat sat = new MarsSciSat();

        
        for(int i = 0; i < 5; i++)
        {
            String msg = inp.nextMessage();
            String[] parts = msg.split("\\s+");
            sat.addProbe(new Rover(parts[0], Double.parseDouble(parts[2]), Double.parseDouble(parts[3])));
        }
        for(int i = 0; i < 3; i++)
        {
            String msg = inp.nextMessage();
            String[] parts = msg.split("\\s+");
            sat.addProbe(new Drone(parts[0], Double.parseDouble(parts[2]), Double.parseDouble(parts[3])));
        }

        try
        {
            while(System.in.available() == 0)
            {
                String msg = inp.nextMessage();
                while(msg != null)
                {
                    sat.processMessage(msg);
                    msg = inp.nextMessage();
                }

                sat.performSol();

                Thread.sleep(1000);
            }
        }
        catch(IOException e) { System.out.println("Error reading user input"); }
        catch(InterruptedException e) { throw new AssertionError(e); }
        finally { sat.close(); }
    }
}

