package com.groupledger.model;

public class Task {
   private int id;
    private String name;
    private String duration;
    private int weight;
    
    public Task(int id, String name, String duration, int weight) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.weight = weight;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getDuration(){
        return duration;
    }

    public int getWeight(){
        return weight;
    }
}
