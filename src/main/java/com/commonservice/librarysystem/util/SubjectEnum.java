package com.commonservice.librarysystem.util;

public enum SubjectEnum {

    PHYSICS(1,"SCIENCE"),
    CHEMISTRY(2, "SCIENCE"),
    BIOLOGY(3, "SCIENCE"),
    MATHS(4, "SCIENCE"),
    SOCIOLOGY(5, "ARTS"),
    PSYCHOLOGY(6,"ARTS"),
    POLITICAL_SCIENCE(7, "ARTS"),
    ECONOMY(8, "ARTS"),
    ACCOUNTING(9, "COMMERCE");



    private int id;
    private String description;

    SubjectEnum(int id, String description){
        this.id=id;
        this.description=description;
    }

    public int getId(){
        return this.id;
    }
    
    public String getDescription(){
        return this.description;
    }

}
