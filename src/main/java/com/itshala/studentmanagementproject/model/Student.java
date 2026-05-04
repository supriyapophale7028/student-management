package com.itshala.studentmanagementproject.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
@Builder
public class Student {
    private int id;
    private String name;
    private String email;
    private String phone;
}
