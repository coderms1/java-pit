// Virtual Pet GUI Assignment
// CIT-215: Java - Professor Hoffman
// Author: Matthew Simone
// Due Date: 3-4-2025

// File: Virtual Pet Gui (VPet_Gui.java)

import java.awt.Image;
import javax.swing.*;
import java.awt.event.*;

public class VPet_Gui extends JFrame {
    private Pet pet;
    private JLabel nameLabel, energyLabel, healthLabel, happinessLabel, petImageLabel, statusImageLabel;
    private JPanel mainPanel;
    private Timer timer;
    private JButton feedButton, playButton, sleepButton;
    private Timer blinkTimer;
    private boolean isBlinking = false;

    // The are flags meant to track if warnings have been shown for each stat below 25
    // Also built to make sure that multiple popups do not occur (isWarningDisplayed)
    private boolean energyWarningShown = false;
    private boolean happinessWarningShown = false;
    private boolean isWarningDisplayed = false;

    private static final String HIGH_HEALTH_STATUS_IMAGE = "Resources/high_health.jpg"; // For health >= 50
    private static final String LOW_HEALTH_STATUS_IMAGE = "Resources/low_health.jpg"; // For health < 50
    private static final String DEAD_STATUS_IMAGE = "Resources/dead.jpg"; // For health <= 0
    private static final int LOW_HEALTH_THRESHOLD = 50; // Beginning level for low health warning
    private static final int BLINK_HEALTH_THRESHOLD = 25; // Beginning level for blinking (health <= 25)

    public VPet_Gui() {
        // Prompt for PET SELECTION
        String[] pets = {"Mufasa", "Sir Howls", "Stretchy"};
        String choice = (String) JOptionPane.showInputDialog(
                null,
                "Choose your pet:",
                "Virtual Pet Selection",
                JOptionPane.QUESTION_MESSAGE,
                null,
                pets,
                "Mufasa"
        );

        if (choice != null) { // User made a selection and gets the built-in stats
            if (choice.equals("Mufasa")) {
                pet = new Pet("Mufasa", 50, 90, 60); // Energy 50, Health 90, Happiness 60
                petImageLabel.setIcon(new ImageIcon("Resources/mufasa1.jpg"));
            } else if (choice.equals("Sir Howls")) {
                pet = new Pet("Sir Howls", 60, 70, 80); // Energy 60, Health 70, Happiness 80
                petImageLabel.setIcon(new ImageIcon("Resources/sirhowls1.jpg"));
            } else if (choice.equals("Stretchy")) {
                pet = new Pet("Stretchy", 40, 60, 90); // Energy 40, Health 60, Happiness 90
                petImageLabel.setIcon(new ImageIcon("Resources/stretchy1.jpg"));
            }
        } else { // User canceled or no selection
            pet = new Pet("Default", 50, 50, 50); // Default pet for BUFFER
            petImageLabel.setIcon(new ImageIcon("Resources/default.jpg"));
        }

        setContentPane(mainPanel);
        setTitle("Virtual Pet");
        setSize(650, 800); // IMAGE SIZE
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Action listeners for buttons
        feedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.feed();
                updateLabels();
                updateImage();
            }
        });

        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.play();
                updateLabels();
                updateImage();
            }
        });

        sleepButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.sleep();
                updateLabels();
                updateImage();
            }
        });

        // Timer (updates every 5 seconds, affects energy if health < 50, happiness if health > 50)
        timer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pet.initTimer(); // Decreases energy if health < 50, happiness if health > 50
                if (pet.getEnergy() <= 0 || pet.getHappiness() <= 0) {
                    pet.decreaseHealth(); // If energy or health <= 0 then DECREASE HEALTH
                } else {
                    pet.initTimer(); // If energy and health are > 0 then KEEP ORIGINAL
                }
                updateLabels();
                updateImage();
                updateStatusImage();
                if (pet.isDead()) {
                    JOptionPane.showMessageDialog(
                            null,
                            pet.getName() + " has run away! Game Over.",
                            "Game Over",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    System.exit(0);
                }
            }
        });
        timer.start();

        // blinkTimer makes the status image BLINK (duh) when HEALTH <= 25
        blinkTimer = new Timer(500, new ActionListener() { // 500ms in between each blink
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isBlinking) {
                    statusImageLabel.setIcon(null); // Hides the image briefly (the blink)
                } else {
                    updateStatusImage(); // Shows the current status image
                }
                isBlinking = !isBlinking;
            }
        });
        blinkTimer.setRepeats(true);

        updateLabels(); // Set initial labels
        updateImage();  // Set initial health status
        setVisible(true);
    }

    private void updateLabels() {
        nameLabel.setText("Name: " + pet.getName());
        energyLabel.setText("💪Energy: " + pet.getEnergy());
        healthLabel.setText("❣️Health: " + pet.getHealth());
        happinessLabel.setText("🎉Happiness: " + pet.getHappiness());

        // Check if a warning is already displayed, and if not, check for NEW warnings
        // Check if STAT (happiness or energy) < 25 - show warning if not already shown
        // This will RESET when HEALTH > 25 and will NOT SEND multiple WARNINGs!

        if (!isWarningDisplayed) {
            // If ENERGY < 25 show a WARNING but ONLY if not already being shown!!!
            if (pet.getEnergy() < 25 && !energyWarningShown) {
                JOptionPane.showMessageDialog(this, "Careful! Pet energy level getting LOW!", "Warning", JOptionPane.WARNING_MESSAGE);
                energyWarningShown = true; // This says - "HEY, there IS a WARNING here!!"
                isWarningDisplayed = true; // Same as above
            } else if (pet.getEnergy() >= 25) {
                energyWarningShown = false;
            }

          // If HAPPINESS < 25 show a WARNING but ONLY if not already being shown!!!
          if (pet.getHappiness() < 25 && !happinessWarningShown) {
                JOptionPane.showMessageDialog(this, "Careful! Pet happiness level getting LOW!", "Warning", JOptionPane.WARNING_MESSAGE);
                happinessWarningShown = true;
                isWarningDisplayed = true;
            } else if (pet.getHappiness() >= 25) {
                happinessWarningShown = false;
            }
        }

        updateStatusImage();
    }

    private void updateImage() {
        ImageIcon petIcon = getPetImage();
        petImageLabel.setIcon(petIcon);
        System.out.println("Loading pet image");
    }

    private void updateStatusImage() {
        if (pet.getHealth() <= 0) { // Game Over (Run Away)
            ImageIcon icon = new ImageIcon(DEAD_STATUS_IMAGE);
            Image img = icon.getImage().getScaledInstance(175, 175, Image.SCALE_SMOOTH);
            statusImageLabel.setIcon(new ImageIcon(img));
            statusImageLabel.setText("");
            blinkTimer.stop(); // Stop blinking when dead
        } else if (pet.getHealth() < LOW_HEALTH_THRESHOLD) { // Low health warning (below 50)
            ImageIcon icon = new ImageIcon(LOW_HEALTH_STATUS_IMAGE);
            Image img = icon.getImage().getScaledInstance(175, 175, Image.SCALE_SMOOTH);
            statusImageLabel.setIcon(new ImageIcon(img));
            statusImageLabel.setText("");
            if (pet.getHealth() <= BLINK_HEALTH_THRESHOLD && !blinkTimer.isRunning()) { // Blink only at 25 or below
                blinkTimer.start();
            } else if (pet.getHealth() > BLINK_HEALTH_THRESHOLD && blinkTimer.isRunning()) {
                blinkTimer.stop();
            }
        } else {
            // Positive/Healthy/Good - health is 50 or above
            ImageIcon icon = new ImageIcon(HIGH_HEALTH_STATUS_IMAGE);
            Image img = icon.getImage().getScaledInstance(175, 175, Image.SCALE_SMOOTH);
            statusImageLabel.setIcon(new ImageIcon(img));
            statusImageLabel.setText("");
            blinkTimer.stop(); // Stop blinking when health > 25
        }
    }

    private ImageIcon getPetImage() {
        String path = "Resources/"; // Resource Directory outside of /scr directory
        System.out.println("Loading pet image: " + path + pet.getName().toLowerCase() + "1.jpg");
        if (pet.getName().equals("Mufasa")) {
            ImageIcon icon = new ImageIcon(path + "mufasa1.jpg");
            Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH); // 300 x 300
            return new ImageIcon(img);
        }
        if (pet.getName().equals("Sir Howls")) {
            ImageIcon icon = new ImageIcon(path + "sirhowls1.jpg");
            Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH); // 300 x 300
            return new ImageIcon(img);
        }
        if (pet.getName().equals("Stretchy")) {
            ImageIcon icon = new ImageIcon(path + "stretchy1.jpg");
            Image img = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH); // 300 x 300
            return new ImageIcon(img);
        }
        // Default image (optional, remove if no default.jpg)
        ImageIcon defaultIcon = new ImageIcon(path + "default.jpg");
        Image defaultImg = defaultIcon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH); // 300 x 300
        return new ImageIcon(defaultImg);
    }

    public static void main(String[] args) {
        new VPet_Gui();
    }
}