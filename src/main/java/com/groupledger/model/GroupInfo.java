package com.groupledger.model;

public class GroupInfo {
    private int id;
    private String name;
    private String memberRole;

    public GroupInfo(int id, String name, String memberRole) {
        this.id = id;
        this.name = name;
        this.memberRole = memberRole;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getMemberRole(){
        return memberRole;
    }
}
