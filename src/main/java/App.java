package main.java;

import javax.swing.*;

import main.java.components.ConnectionForm;

public class App 
{
    public static void main(String[] args)
    {
        System.out.println("Running GUI");

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run()
            {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI()
    {
        JFrame frame = new JFrame("Robot-Car-Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(new ConnectionForm());
        
        frame.pack();
        frame.setVisible(true);
    }
}