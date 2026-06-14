package com.javaguides.ems_backend.dto;

public class EmployeeDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    // No-args constructor
    public EmployeeDto() {
    }

    // Constructor for just firstName and email
    public EmployeeDto(String firstName, String email) {
        this.firstName = firstName;
        this.email = email;
    }

    // Getter and Setter for id
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Getter and Setter for firstName
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Getter and Setter for lastName
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Getter and Setter for email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
