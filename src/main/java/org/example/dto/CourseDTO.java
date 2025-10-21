package org.example.dto;

import lombok.Data;

@Data
public class CourseDTO {
    private int id;
    private String name;
    private String description;
    private int credit;
    public int authorId;
}
