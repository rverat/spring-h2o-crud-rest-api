package com.example.demo.crud.expose.web;

import com.example.demo.crud.person.business.PersonService;
import com.example.demo.crud.person.mapper.PersonMapper;
import com.example.demo.crud.person.model.business.Person;
import com.example.demo.crud.person.model.business.PersonResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;
    private final PersonMapper personMapper;

    @GetMapping
    public ResponseEntity<List<PersonResponse>> getAll() {
        List<PersonResponse> responses = personService.getAll().stream()
                .map(personMapper::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponse> getById(@PathVariable("id") String id) {
        Person person = personService.getById(id);
        return ResponseEntity.ok(personMapper.toResponse(person));
    }

    @PostMapping
    public ResponseEntity<PersonResponse> create(@RequestBody Person person) {
        Person created = personService.create(person);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(personMapper.toResponse(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonResponse> update(@PathVariable("id") String id,
                                                 @RequestBody Person person) {
        Person updated = personService.update(id, person);
        return ResponseEntity.ok(personMapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        personService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
