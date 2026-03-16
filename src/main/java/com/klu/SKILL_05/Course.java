package com.klu.SKILL_05;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private int id = 301;
    private String course = "java ";
    private String dateOfCompletion = "10-feb-2026";

    @Override
    public String toString() {
        return "Course [id=" + id +
               ", course=" + course +
               ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
