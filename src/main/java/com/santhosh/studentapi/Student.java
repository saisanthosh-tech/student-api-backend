package com.santhosh.studentapi;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
@Entity
public class Student{
    @Id
    private int id;
    @NotBlank(message = "Blank")
    private String name;

    public Student(){}

    public Student(int id,String name){
        this.id=id;
        this.name=name;
    }

    public void setId(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

}
