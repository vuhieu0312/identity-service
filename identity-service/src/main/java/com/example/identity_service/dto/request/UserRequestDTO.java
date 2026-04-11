package com.example.identity_service.dto.request;

import com.example.identity_service.util.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import static com.example.identity_service.util.Gender.*;

public class UserRequestDTO implements Serializable {
    @NotBlank(message = "firstName must be not blank")
    private String firstName;
    @NotNull(message = "lastName must be not null")
    private String lastName;

    @Email(message = "email invalid format")
    private String email;

    //@Pattern(regexp = "\\d{10}$", message = "phone invalid format")
    @PhoneNumber
    private String phone;

    @NotNull(message = "dateOfBirth must be not null")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "MM/dd/yyyy")
    private Date dateOfBirth;

    @EnumPattern(name = "status", regexp = "ACTIVE|INACTIVE", message = "status must be ACTIVE, INACTIVE")
    private UserStatus status;

    //@EnumPattern(name = "gender", regexp = "MALE|FEMALE|OTHER")
    @GenderSubset(anyOf = {MALE, FEMALE})
    private Gender gender;

    @NotNull(message = "username must be not null")
    private String username;

    @NotNull(message = "password must be not null")
    private String password;

    @NotNull(message = "type must be not null")
    @EnumValue(name = "type", enumClass = UserType.class)
    private String type;

    @NotEmpty
    private List<String> permission;

    public @NotNull(message = "dateOfBirth must be not null") Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(@NotNull(message = "dateOfBirth must be not null") Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public UserRequestDTO(String email, String firstName, String lastName, String phone) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    public UserStatus getStatus() {
        return status;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public @NotEmpty List<String> getPermission() {
        return permission;
    }

    public void setPermission(@NotEmpty List<String> permission) {
        this.permission = permission;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public @NotNull(message = "username must be not null") String getUsername() {
        return username;
    }

    public void setUsername(@NotNull(message = "username must be not null") String username) {
        this.username = username;
    }

    public @NotNull(message = "password must be not null") String getPassword() {
        return password;
    }

    public void setPassword(@NotNull(message = "password must be not null") String password) {
        this.password = password;
    }

    public @NotNull(message = "type must be not null") String getType() {
        return type;
    }

    public void setType(@NotNull(message = "type must be not null") String type) {
        this.type = type;
    }
}
