package com.awd.candidat.dto;

import java.time.LocalDate;

public class JobDTO {
    private Long id;
    private String name;
    private String description;
    private boolean available;
    private LocalDate date;

    public JobDTO() {
    }

    public JobDTO(Long id, String name, String description,
                  boolean available, LocalDate date) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.available = available;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}