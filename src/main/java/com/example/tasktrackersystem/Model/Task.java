package com.example.tasktrackersystem.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {

    private String title;
    private Integer id;
    private String description;
    private boolean status;


}
