package com.example.demo.crud.person.business.impl;

import com.example.demo.crud.person.dao.PersonDao;
import com.example.demo.crud.person.mapper.PersonMapper;
import com.example.demo.crud.person.model.business.Person;
import com.example.demo.crud.person.model.thirdparty.PersonEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonServiceImplTest {

    @Mock
    private PersonDao personDao;

    @Mock
    private PersonMapper personMapper;

    @InjectMocks
    private PersonServiceImpl service;

    private Person samplePerson() {
        return Person.builder()
                .id("1")
                .firstName("John")
                .lastName("Doe")
                .documentNumber("ABC123")
                .age(30)
                .salary(new BigDecimal("1000"))
                .birthDate(LocalDate.of(1995, 1, 1))
                .createdAt(LocalDateTime.now())
                .active(true)
                .email("john.doe@example.com")
                .phoneNumber("123456789")
                .gender("MALE")
                .notes("notes")
                .build();
    }

    private PersonEntity sampleEntity() {
        return PersonEntity.builder()
                .id("1")
                .firstName("John")
                .lastName("Doe")
                .documentNumber("ABC123")
                .age(30)
                .salary(new BigDecimal("1000"))
                .birthDate(LocalDate.of(1995, 1, 1))
                .createdAt(LocalDateTime.now())
                .active(true)
                .email("john.doe@example.com")
                .phoneNumber("123456789")
                .gender(PersonEntity.Gender.MALE)
                .notes("notes")
                .build();
    }

    @Test
    void getAll_returnsMappedList() {
        PersonEntity e = sampleEntity();
        Person b = samplePerson();

        when(personDao.findAll()).thenReturn(List.of(e));
        when(personMapper.toBusiness(e)).thenReturn(b);

        List<Person> result = service.getAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(b, result.get(0));

        verify(personDao).findAll();
        verify(personMapper).toBusiness(e);
    }

    @Test
    void getById_found() {
        PersonEntity e = sampleEntity();
        Person b = samplePerson();

        when(personDao.findById("1")).thenReturn(Optional.of(e));
        when(personMapper.toBusiness(e)).thenReturn(b);

        Person result = service.getById("1");

        assertEquals(b, result);
        verify(personDao).findById("1");
        verify(personMapper).toBusiness(e);
    }

    @Test
    void getById_notFound_throws() {
        when(personDao.findById("1")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.getById("1"));

        verify(personDao).findById("1");
        verifyNoMoreInteractions(personMapper);
    }

    @Test
    void create_savesAndReturns() {
        Person input = samplePerson();
        PersonEntity entityFromMapper = sampleEntity();
        // simulate saved entity with generated id
        PersonEntity savedEntity = PersonEntity.builder()
                .id("generated-id")
                .firstName(entityFromMapper.getFirstName())
                .lastName(entityFromMapper.getLastName())
                .documentNumber(entityFromMapper.getDocumentNumber())
                .build();

        Person expected = samplePerson();

        when(personMapper.toEntity(input)).thenReturn(entityFromMapper);
        when(personDao.save(any(PersonEntity.class))).thenReturn(savedEntity);
        when(personMapper.toBusiness(savedEntity)).thenReturn(expected);

        Person result = service.create(input);

        assertEquals(expected, result);

        ArgumentCaptor<PersonEntity> captor = ArgumentCaptor.forClass(PersonEntity.class);
        verify(personMapper).toEntity(input);
        verify(personDao).save(captor.capture());
        // id must be nulled before save
        assertNull(captor.getValue().getId());
        verify(personMapper).toBusiness(savedEntity);
    }

    @Test
    void update_success_updatesFieldsAndReturns() {
        Person input = samplePerson();
        PersonEntity existing = sampleEntity();

        PersonEntity updatedEntity = sampleEntity();
        updatedEntity.setFirstName("JohnUpdated");

        Person expected = samplePerson();

        when(personDao.findById("1")).thenReturn(Optional.of(existing));
        when(personDao.save(existing)).thenReturn(updatedEntity);
        when(personMapper.toBusiness(updatedEntity)).thenReturn(expected);

        Person result = service.update("1", input);

        assertEquals(expected, result);
        // ensure fields were copied to existing entity
        assertEquals(input.getFirstName(), existing.getFirstName());
        assertEquals(input.getLastName(), existing.getLastName());
        assertEquals(input.getDocumentNumber(), existing.getDocumentNumber());
        assertEquals(input.getEmail(), existing.getEmail());
        assertEquals(PersonEntity.Gender.valueOf(input.getGender()), existing.getGender());

        verify(personDao).findById("1");
        verify(personDao).save(existing);
        verify(personMapper).toBusiness(updatedEntity);
    }

    @Test
    void update_notFound_throws() {
        when(personDao.findById("1")).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.update("1", samplePerson()));

        verify(personDao).findById("1");
        verifyNoMoreInteractions(personDao);
    }

    @Test
    void delete_success_callsDao() {
        when(personDao.existsById("1")).thenReturn(true);

        service.delete("1");

        verify(personDao).existsById("1");
        verify(personDao).deleteById("1");
    }

    @Test
    void delete_notFound_throws() {
        when(personDao.existsById("1")).thenReturn(false);

        assertThrows(RuntimeException.class, () -> service.delete("1"));

        verify(personDao).existsById("1");
        verify(personDao, never()).deleteById(any());
    }
}

