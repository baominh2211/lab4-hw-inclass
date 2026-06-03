package com.animal;

public class Animal {
    private String name;
    private int image;

    private String description;
    public Animal(String name, int image) {
        this.name = name;
        this.image = image;
    }
    public Animal(String name, int image, String description) {
        this.name = name;
        this.image = image;
        this.description = description;
    }
    public String getAnimalName() {
        return name;
    }
    public int getAnimalImage() {
        return image;
    }
    public String getDescription() {
        return description;
    }
    public void setAnimalName(String name) {
        this.name = name;
    }
    public void setAnimalImage(int image) {
        this.image = image;
    }
    public void setDescription(String description) {
        this.description = description;
    }

}
