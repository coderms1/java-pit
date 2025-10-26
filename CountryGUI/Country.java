// World Map GUI w/ Files
// Java (CIT-215) w/ Professor Hoffman
// Coder: Matthew Simone
// Due Date: 3-25-2025

// File: Country.java

public class Country {
    private String name;
    private String capital;
    private String language;
    private String imagefile;

    // Constructor
    public Country(String name, String capital, String language, String imagefile) {
        this.name = name;
        this.capital = capital;
        this.language = language;
        this.imagefile = imagefile;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCapital() {
        return capital;
    }

    public String getLanguage() {
        return language;
    }

    public String getImagefile() {
        return imagefile;
    }

    // toString method for GUI display
    @Override
    public String toString() {
        return name + "'s capital is " + capital + " and its primary language is " + language;
    }
}