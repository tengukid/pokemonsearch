package com.example.demo;

public class PokemonPatchResponseDTO {
    private int id;

    public PokemonPatchResponseDTO(int id, String name, String type, String region, double weight, double height) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.region = region;
        this.weight = weight;
        this.height = height;
    }

    private String name;
    private String type;
    private String region;
    private double weight;
    private double height;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }




}
