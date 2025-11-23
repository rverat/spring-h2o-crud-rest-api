package com.example.demo.crud.person.model.thirdparty;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "PERSONS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonEntity {

    // PRIMARY KEY (UUID)
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID", nullable = false)
    @JsonProperty("id")
    @Pattern(regexp = "[a-zA-Z0-9-]+", message = "id must be alphanumeric")
    private String id;

    // BASIC PERSONAL DATA
    @JsonProperty("firstName")
    @Column(name = "FIRST_NAME", nullable = false)
    @Pattern(regexp = "[a-zA-Z0-9]+", message = "firstName must be alphanumeric")
    private String firstName;

    @JsonProperty("lastName")
    @Column(name = "LAST_NAME", nullable = false)
    @Pattern(regexp = "[a-zA-Z0-9]+", message = "lastName must be alphanumeric")
    private String lastName;

    @JsonProperty("documentNumber")
    @Column(name = "DOCUMENT_NUMBER", nullable = false, unique = true)
    @Pattern(regexp = "[a-zA-Z0-9]+", message = "documentNumber must be alphanumeric")
    private String documentNumber;

    // NEW FIELDS
    @JsonProperty("age")
    @Column(name = "AGE")
    private Integer age;

    @JsonProperty("salary")
    @Column(name = "SALARY", precision = 12, scale = 2)
    private BigDecimal salary;

    @JsonProperty("birthDate")
    @Column(name = "BIRTH_DATE")
    private LocalDate birthDate;

    @JsonProperty("createdAt")
    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @JsonProperty("active")
    @Column(name = "ACTIVE")
    private Boolean active;

    @JsonProperty("email")
    @Column(name = "EMAIL", unique = true)
    @Email(message = "email should be valid")
    private String email;

    @JsonProperty("phoneNumber")
    @Column(name = "PHONE_NUMBER")
    @Pattern(regexp = "[0-9+]+", message = "phoneNumber must be numeric or +")
    private String phoneNumber;

    // OPTIONAL ENUM FIELD
    @JsonProperty("gender")
    @Enumerated(EnumType.STRING)
    @Column(name = "GENDER")
    private Gender gender;

    // LONG TEXT FIELD
    @JsonProperty("notes")
    @Column(name = "NOTES", columnDefinition = "TEXT")
    private String notes;

    public enum Gender {
        MALE, FEMALE, OTHER
    }
}

