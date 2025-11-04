package com.gcp_cloud_sql.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;

import jakarta.persistence.Id;
@Entity
public class Employee {
    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String email;


    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Employee(Integer id, String name,String email) {
        this.id = id;
        this.name = name;
        this.email=email;
    }


    public Employee() {
    }
}
