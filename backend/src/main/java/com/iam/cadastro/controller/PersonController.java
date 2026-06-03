package com.iam.cadastro.controller;

import com.iam.cadastro.dto.PersonRequest;
import com.iam.cadastro.dto.PersonResponse;
import com.iam.cadastro.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public ResponseEntity<PersonResponse> register(@Valid @RequestBody PersonRequest request) {
        PersonResponse response = personService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
