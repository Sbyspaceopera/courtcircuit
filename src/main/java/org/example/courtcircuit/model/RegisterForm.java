// Fait par claude Opus 5.5 sur base des labo et de la BD
package org.example.courtcircuit.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterForm {

    public RegisterForm() {}

    @NotBlank
    @Size(min = 3, max = 50)
    // No spaces: Spring Security removes them when the client logs in
    @Pattern(regexp = "[A-Za-z0-9._-]*")
    private String username;

    @NotBlank
    @Size(min = 8, max = 72)
    private String password;

    @NotBlank
    private String confirmPassword;

    @NotBlank
    @Size(max = 100)
    private String firstName;

    @NotBlank
    @Size(max = 100)
    private String lastName;

    @NotBlank
    @Size(max = 254)
    @Email(regexp = ".+@.+\\..+")
    private String email;

    @NotBlank
    @Pattern(regexp = "\\+?[0-9]( ?[0-9]){7,14}")
    private String phone;

    // optional
    @Size(max = 100)
    private String company;

    @NotBlank
    @Size(max = 150)
    private String streetName;

    @NotBlank
    @Size(max = 20)
    private String numInStreet;

    // optional
    @Size(max = 20)
    private String box;

    @NotNull
    private Integer localityId;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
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

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public String getNumInStreet() {
        return numInStreet;
    }

    public void setNumInStreet(String numInStreet) {
        this.numInStreet = numInStreet;
    }

    public String getBox() {
        return box;
    }

    public void setBox(String box) {
        this.box = box;
    }

    public Integer getLocalityId() {
        return localityId;
    }

    public void setLocalityId(Integer localityId) {
        this.localityId = localityId;
    }
}
