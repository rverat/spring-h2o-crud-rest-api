package com.example.demo.crud.person.business.impl;

import com.example.demo.crud.person.business.PersonService;
import com.example.demo.crud.person.dao.PersonDao;
import com.example.demo.crud.person.mapper.PersonMapper;
import com.example.demo.crud.person.model.business.Person;
import com.example.demo.crud.person.model.thirdparty.PersonEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PersonServiceImpl implements PersonService {

    private final PersonDao personDao;
    private final PersonMapper personMapper;

    @Override
    @Transactional(readOnly = true)
    public List<Person> getAll() {
        return personDao.findAll()
                .stream()
                .map(personMapper::toBusiness)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Person getById(String id) {
        PersonEntity entity = personDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found: " + id));
        return personMapper.toBusiness(entity);
    }

    @Override
    public Person create(Person person) {
        PersonEntity entity = personMapper.toEntity(person);
        entity.setId(null); // para que genere UUID
        PersonEntity saved = personDao.save(entity);
        return personMapper.toBusiness(saved);
    }

    @Override
    public Person update(String id, Person person) {
        PersonEntity existing = personDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found: " + id));

        existing.setFirstName(person.getFirstName());
        existing.setLastName(person.getLastName());
        existing.setDocumentNumber(person.getDocumentNumber());
        existing.setAge(person.getAge());
        existing.setSalary(person.getSalary());
        existing.setBirthDate(person.getBirthDate());
        existing.setCreatedAt(person.getCreatedAt());
        existing.setActive(person.getActive());
        existing.setEmail(person.getEmail());
        existing.setPhoneNumber(person.getPhoneNumber());
        existing.setGender(PersonEntity.Gender.valueOf(person.getGender()));
        existing.setNotes(person.getNotes());

        PersonEntity updated = personDao.save(existing);

        return personMapper.toBusiness(updated);
    }

    @Override
    public void delete(String id) {
        if (!personDao.existsById(id)) {
            throw new RuntimeException("Person not found: " + id);
        }
        personDao.deleteById(id);
    }
}
