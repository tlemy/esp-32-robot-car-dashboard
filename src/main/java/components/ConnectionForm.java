package main.java.components;

import javax.swing.*;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.text.Format;

public class ConnectionForm extends JPanel implements ActionListener // Create a panel that responds to action events
{
    private String IP_FIELD = "IP"; // Constant identifier for the IP address text field

    public ConnectionForm() // Constructor to initialize the connection form
    {
        setLayout(new BorderLayout()); // Set the main layout manager to BorderLayout // Set the main layout manager to BorderLayout
        

        // field
        JTextField textField = new JTextField(12); // Create formatted text field with IPv4 address validation
        textField.setActionCommand(IP_FIELD); // Set action command identifier for this field
        textField.addActionListener(this); // Register this class to listen for Enter key presses

        // label
        JLabel textLabel = new JLabel(IP_FIELD + ": "); // Create label showing "IP: "
        textLabel.setLabelFor(textField); // Associate this label with the text field for accessibility

        // action label
        JLabel actionLabel = new JLabel("Enter ip address of robot"); // Create instruction label
        actionLabel.setBorder(BorderFactory.createEmptyBorder(12, 0, 5, 0)); // Add 12 pixels padding on top
        
        // Layout manager
        GridBagLayout subContainerGridbag = new GridBagLayout(); // Create flexible grid-based layout manager
        GridBagLayout containerGridbag = new GridBagLayout();

        // sub container
        JPanel subContainer = new JPanel(); // Create container panel to hold all form components
        GridBagConstraints elementsConstraints = new GridBagConstraints(); // Create constraints object to control component positioning
        
        elementsConstraints.gridwidth = GridBagConstraints.REMAINDER; // Make components span to the end of the row
        elementsConstraints.anchor = GridBagConstraints.WEST; // Align components to the left (west) side
        elementsConstraints.weightx = 1.0; // Allow components to expand horizontally to fill available space // Allow components to expand horizontally to fill available space
        elementsConstraints.weighty = 1.0;

        subContainer.setLayout(subContainerGridbag); // Apply the GridBagLayout to the container
        subContainer.setBorder( // Create a compound border with title and padding
            BorderFactory.createCompoundBorder( // Combine two borders together
                BorderFactory.createTitledBorder("Connection Form"), // Outer border with "Connection Form" title
                BorderFactory.createEmptyBorder(5, 20, 5, 5) // Inner border with 5 pixels padding on all sides
            )
        ); // Create a compound border with title and padding

        subContainer.add(actionLabel, elementsConstraints); // Add instruction label to container with constraints
        subContainer.add(textLabel, elementsConstraints); // Add "IP-Field: " label to contai   ner
        subContainer.add(textField, elementsConstraints); // Add IP address text input field to container

        // container
        JPanel container = new JPanel();
        GridBagConstraints subContainerConstraint = new GridBagConstraints();

        subContainerConstraint.gridwidth = GridBagConstraints.REMAINDER; // gridwidth: specifies how many cells wide a component should span (expects an integer, e.g., 1, 2, or GridBagConstraints.REMAINDER)
        subContainerConstraint.anchor = GridBagConstraints.CENTER; // anchor: specifies the position where component should be placed within its cell (expects a position constant like CENTER, WEST, etc.)

        container.setLayout(containerGridbag);
        container.add(subContainer, subContainerConstraint); // Add the container panel to the main ConnectionForm panel

        add(container);
    }

    @Override // Override the ActionListener interface method
    public void actionPerformed(ActionEvent e) // Handle action events (Enter key press)
    {
        if (IP_FIELD.equals(e.getActionCommand())) // Check if the event came from the IP field
        {
            JTextField textField = (JTextField)e.getSource(); // Get the text field that triggered the event

            System.out.println(textField.getText()); // Print the entered IP address to console
        }
    }
}