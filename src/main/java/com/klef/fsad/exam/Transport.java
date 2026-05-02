package com.klef.fsad.exam;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column;

@Entity
@Table(name = "Transport_table")
public class Transport {

    @Id
    private int id;

    @Column(name = "Transport_name")
    private String name;

    @Column(name = "Transport_date")
    private String date;

    @Column(name = "Transport_status")
    private String status;

    public Transport() {
    }

    public Transport(int id, String name, String date, String status) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    } 

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    } 

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    } 

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}