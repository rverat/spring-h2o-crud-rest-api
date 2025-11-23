package com.example.demo.crud.person.business;

import com.example.demo.crud.person.model.business.Person;

import java.util.List;

public interface PersonService {

    List<Person> getAll();

    Person getById(String id);

    Person create(Person person);

    Person update(String id, Person person);

    void delete(String id);
}
