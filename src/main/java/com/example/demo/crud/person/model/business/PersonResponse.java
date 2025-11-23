package com.example.demo.crud.person.model.business;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonResponse {

    private String id;
    private String fullName;
    private String documentNumber;

    private Integer age;
    private BigDecimal salary;
    private LocalDate birthDate;
    private LocalDateTime createdAt;
    private Boolean active;
    private String email;
    private String phoneNumber;
    private String gender;
    private String notes;
}
