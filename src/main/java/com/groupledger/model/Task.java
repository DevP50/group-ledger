package com.groupledger.model;

public class Task {
   private int id;
   private int groupId;
    private String name;
    private String description;
    private String assignedTo;
    private int points;
    private String status;
    

    public Task(int id, int groupId, String name, String description, String assignedTo, int points, String  status) {
        this.id = id;
        this.groupId = groupId;     
        this.name = name;
        this.description = description;
        this.assignedTo = assignedTo;
        this.points = points;
        this.status = status;
      
    }

    public int getId(){
        return id;
    }

    public int getGroupId() {
        return groupId;
    }

    public String getDescription() {
        return description;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public int getPoints() {
        return points;
    }

    public String getStatus() {
        return status;  
    }

    public String getName() {
        return name;
    }
}
