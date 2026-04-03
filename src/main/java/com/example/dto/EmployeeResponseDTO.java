package com.example.dto;

import com.example.model.Employee;

public class EmployeeResponseDTO {
    private String username;
    private String name;
    private String email;
    private String contactNumber;
    private String position;
    private Integer age;
    private String address;

    public EmployeeResponseDTO(String username, String name, String email,
                               String contactNumber, String position,
                               Integer age, String address) {
        this.username = username;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
        this.position = position;
        this.age = age;
        this.address = address;
    }

    public static EmployeeResponseDTO from(Employee emp) {
        return new EmployeeResponseDTO(
            emp.getUsername(), emp.getName(), emp.getEmail(),
            emp.getContactNumber(), emp.getPosition(),
            emp.getAge(), emp.getAddress()
        );
    }

    public String getUsername() { return username; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContactNumber() { return contactNumber; }
    public String getPosition() { return position; }
    public Integer getAge() { return age; }
    public String getAddress() { return address; }
}
