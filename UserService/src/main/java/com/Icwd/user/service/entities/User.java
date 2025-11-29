package com.Icwd.user.service.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "micro_users")

public class User {

    @Id

    private String userId;

    @Column(name = "NAME", length = 20)

    @NotBlank(message = "Name is required")
    private String name;

    @Column(name = "EMAIL")
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @Column(name = "ABOUT")
    @NotBlank(message = "About is required")
    private String about;

    @Transient
    private List<Rating> ratings;


    public User() {
    }

    public User(String userId, String name, String email, String about, List<Rating> ratings) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.about = about;
        this.ratings = ratings;
    }




    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public @NotBlank(message = "Name is required") String getName() {
        return name;
    }

    public void setName(@NotBlank(message = "Name is required") String name) {
        this.name = name;
    }

    public @Email(message = "Email should be valid") @NotBlank(message = "Email is required") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Email should be valid") @NotBlank(message = "Email is required") String email) {
        this.email = email;
    }

    public @NotBlank(message = "About is required") String getAbout() {
        return about;
    }

    public void setAbout(@NotBlank(message = "About is required") String about) {
        this.about = about;
    }

    public List<Rating> getRatings() {
        return ratings;
    }

    public void setRatings(List<Rating> ratings) {
        this.ratings = ratings;
    }
}
