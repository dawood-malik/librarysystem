package com.commonservice.librarysystem.model;

import lombok.Data;

@Data
public class Book {
    private int id;
    private String name;
    private String subject;
    private int count;
    private long price;
}
