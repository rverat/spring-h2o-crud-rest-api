package com.example.demo.crud.person.mapper;

import com.example.demo.crud.person.model.business.Person;
import com.example.demo.crud.person.model.business.PersonResponse;
import com.example.demo.crud.person.model.thirdparty.PersonEntity;

public class PersonMapper {

    public PersonEntity toEntity(Person person) {
        if (person == null) return null;

        return PersonEntity.builder()
                .id(person.getId())
                .firstName(person.getFirstName())
                .lastName(person.getLastName())
                .documentNumber(person.getDocumentNumber())
                .age(person.getAge())
                .salary(person.getSalary())
                .birthDate(person.getBirthDate())
                .createdAt(person.getCreatedAt())
                .active(person.getActive())
                .email(person.getEmail())
                .phoneNumber(person.getPhoneNumber())
                .gender(PersonEntity.Gender.valueOf(person.getGender()))
                .notes(person.getNotes())
                .build();
    }

    public Person toBusiness(PersonEntity entity) {
        if (entity == null) return null;

        return Person.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .documentNumber(entity.getDocumentNumber())
                .age(entity.getAge())
                .salary(entity.getSalary())
                .birthDate(entity.getBirthDate())
                .createdAt(entity.getCreatedAt())
                .active(entity.getActive())
                .email(entity.getEmail())
                .phoneNumber(entity.getPhoneNumber())
                .gender(String.valueOf(entity.getGender()))
                .notes(entity.getNotes())
                .build();
    }

    public PersonResponse toResponse(Person person) {
        if (person == null) return null;

        return PersonResponse.builder()
                .id(person.getId())
                .fullName(person.getFirstName() + " " + person.getLastName())
                .documentNumber(person.getDocumentNumber())
                .age(person.getAge())
                .salary(person.getSalary())
                .birthDate(person.getBirthDate())
                .createdAt(person.getCreatedAt())
                .active(person.getActive())
                .email(person.getEmail())
                .phoneNumber(person.getPhoneNumber())
                .gender(person.getGender())
                .notes(person.getNotes())
                .build();
    }
}
