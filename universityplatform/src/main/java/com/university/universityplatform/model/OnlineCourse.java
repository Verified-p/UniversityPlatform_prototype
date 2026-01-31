package com.university.universityplatform.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ONLINE")
public class OnlineCourse extends Course {

    private String platform;

    public OnlineCourse() {
        super(); // default constructor
    }

    public OnlineCourse(String courseCode, String title, String platform) {
        super(courseCode, title, "ONLINE", platform); // now matches parent constructor
        this.platform = platform;
    }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }
}
