package com.fujilanka.lostfound.dto;

public class ItemDTO {

    private Long id;
    private String name;
    private String type;
    private String location;
    private boolean returned;

    public ItemDTO(Long id, String name, String type, String location, boolean returned) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.location = location;
        this.returned = returned;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getLocation() { return location; }
    public boolean isReturned() { return returned; }
}