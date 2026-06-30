package com.fr3nzy.spring_data_jpa.model;

import jakarta.persistence.Table;
import jdk.jfr.DataAmount;
import lombok.Data;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Data
@Component
@Scope("prototype")
@Entity

public class Student {

    //properties
    @Id
    private int rollNo;
    private String name;
    private int marks;



    //getters and setters
//    public int getRollNo() {
//        return rollNo;
//    }
//    public void setRollNo(int rollNo) {
//        this.rollNo = rollNo;
//    }
//    public String getName() {
//        return name;
//    }
//    public void setName(String name) {
//        this.name = name;
//    }
//    public int getMarks() {
//        return marks;
//    }
//    public void setMarks(int marks) {
//        this.marks = marks;
//    }

//    @Override
//    public String toString() {
//        return "Student{" +
//                "rollNo=" + rollNo +
//                ", name='" + name + '\'' +
//                ", marks=" + marks +
//                '}';
//    }
}