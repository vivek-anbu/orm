package com.example.orm.model;

import jakarta.persistence.*;

@Embeddable
public class ProjectLocation {
    private String city;
    private String country;

    protected ProjectLocation() {
    }

    public ProjectLocation(String city, String country) {
        this.city = city;
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }
}
