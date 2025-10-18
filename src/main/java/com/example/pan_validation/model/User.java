package com.example.pan_validation.model;

import com.example.pan_validation.validation.ValidatePAN;

public class User {
    @ValidatePAN
    private String pan;

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }
}
