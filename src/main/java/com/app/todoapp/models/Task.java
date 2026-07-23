package com.app.todoapp.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
//    for generated value we want to just get it like 1 2 3 etc.. so using this generated value with a strategy
//    @data  is a combination of multiple functionalities like tostring , getter , setter ,requiresargsconstructor
    private Long id;
    private String title;
    private boolean completed;

}
