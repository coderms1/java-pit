// World Map GUI w/ Files
// Java (CIT-215) w/ Professor Hoffman
// Coder: Matthew Simone
// Due Date: 3-25-2025

// File: CountryGUI.java

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class CountryGUI {
    private JPanel panel1;
    private JLabel imageLabel;
    private JLabel outputLabel;
    private JButton nextButton;
    private Country[] countryArray = new Country[10];

    private int i = 0;  // This is the index to track which country is displayed
    // CountryGUI Constructor
    public CountryGUI() {
        panel1.setPreferredSize(new Dimension(550, 300));
        // LOADs the Data File when GUI is initiated
        loadFile();
        // This is the NEXT BUTTON's action listener
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nextCountry();
            }
        });
        // Shows the first country *
        showCountry();
    }
    private void loadFile() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(getClass().getClassLoader().getResourceAsStream("countries-data.csv")));
            String line;
            int i = 0;
            reader.readLine();
            while ((line = reader.readLine()) != null && i < countryArray.length) {
                System.out.println(line);
                String[] data = line.split(",");
                Country c = new Country(data[0], data[1], data[2], data[3]);
                countryArray[i] = c;
                System.out.println(c.getName());
                i++;
            }
            reader.close();
            System.out.println(i);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // METHOD to SHOW the current country's info in the GUI
    private void showCountry() {
        if (countryArray[i] != null) {
            Country c = countryArray[i];
            String imagefile = c.getImagefile();
            ImageIcon img = new ImageIcon(getClass().getClassLoader().getResource("map-images/" + imagefile));
            imageLabel.setIcon(img);
            outputLabel.setText(c.toString());

        }
    }

    // METHOD to move through the Country Array (NEXT)
    private void nextCountry() {
        i++;
        if (i >= countryArray.length || countryArray[i] == null) {
            i = 0; // Loops Array back to start 🔁
        }
        showCountry();
    }

    // MAIN method that runs the GUI
    public static void main(String[] args) {
        JFrame frame = new JFrame("CountryGUI");
        frame.setContentPane(new CountryGUI().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack(); // Sizes frame
        frame.setLocationRelativeTo(null); // Centers frame automatically
        frame.setVisible(true); // Sets frame to Center (as well)
    }

    // METHOD to ensure proper GUI function
    private void createUIComponents() {
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
    }
}