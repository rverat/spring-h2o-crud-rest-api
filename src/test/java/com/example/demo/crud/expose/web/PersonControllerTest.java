package com.example.demo.crud.expose.web;

import com.example.demo.crud.person.business.PersonService;
import com.example.demo.crud.person.mapper.PersonMapper;
import com.example.demo.crud.person.model.business.Person;
import com.example.demo.crud.person.model.business.PersonResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonControllerTest {

    @Mock
    private PersonService personService;

    @Mock
    private PersonMapper personMapper;

    @InjectMocks
    private PersonController controller;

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
                .gender("M")
                .notes("notes")
                .build();
    }

    private PersonResponse sampleResponse() {
        return PersonResponse.builder()
                .id("1")
                .fullName("John Doe")
                .documentNumber("ABC123")
                .age(30)
                .salary(new BigDecimal("1000"))
                .birthDate(LocalDate.of(1995, 1, 1))
                .createdAt(LocalDateTime.now())
                .active(true)
                .email("john.doe@example.com")
                .phoneNumber("123456789")
                .gender("M")
                .notes("notes")
                .build();
    }

    @Test
    void getAll_returnsMappedList() {
        Person p = samplePerson();
        PersonResponse resp = sampleResponse();

        when(personService.getAll()).thenReturn(List.of(p));
        when(personMapper.toResponse(p)).thenReturn(resp);

        ResponseEntity<List<PersonResponse>> response = controller.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(resp, response.getBody().get(0));

        verify(personService, times(1)).getAll();
        verify(personMapper, times(1)).toResponse(p);
    }

    @Test
    void getById_returnsMappedPerson() {
        Person p = samplePerson();
        PersonResponse resp = sampleResponse();

        when(personService.getById("1"))
                .thenReturn(p);
        when(personMapper.toResponse(p)).thenReturn(resp);

        ResponseEntity<PersonResponse> response = controller.getById("1");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(resp, response.getBody());

        verify(personService).getById("1");
        verify(personMapper).toResponse(p);
    }

    @Test
    void create_returnsCreatedAndMapped() {
        Person input = samplePerson();
        Person created = samplePerson();
        PersonResponse resp = sampleResponse();

        when(personService.create(input)).thenReturn(created);
        when(personMapper.toResponse(created)).thenReturn(resp);

        ResponseEntity<PersonResponse> response = controller.create(input);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(resp, response.getBody());

        verify(personService).create(input);
        verify(personMapper).toResponse(created);
    }

    @Test
    void update_returnsOkAndMapped() {
        Person input = samplePerson();
        Person updated = samplePerson();
        PersonResponse resp = sampleResponse();

        when(personService.update(eq("1"), any(Person.class))).thenReturn(updated);
        when(personMapper.toResponse(updated)).thenReturn(resp);

        ResponseEntity<PersonResponse> response = controller.update("1", input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(resp, response.getBody());

        verify(personService).update("1", input);
        verify(personMapper).toResponse(updated);
    }

    @Test
    void delete_callsServiceAndReturnsNoContent() {
        doNothing().when(personService).delete("1");

        ResponseEntity<Void> response = controller.delete("1");

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        verify(personService).delete("1");
    }
}

