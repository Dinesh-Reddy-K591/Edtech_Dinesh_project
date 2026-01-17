package com.dinesh.edtechstudentplatform.model;

import jakarta.persistence.*;

@Entity
@Table(name="course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String discription;
    public  Course(){}
    public  Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public String getTitle(){
        return  title;
    }
    public void setTitle(String title){
        this.title=title;
    }
    public String getDiscription(){
        return discription;
    }
    public void setDiscription(String discription){
        this.discription=discription;
    }
}
