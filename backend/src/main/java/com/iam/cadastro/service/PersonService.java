package com.iam.cadastro.service;

import com.iam.cadastro.domain.Person;
import com.iam.cadastro.dto.PersonRequest;
import com.iam.cadastro.dto.PersonResponse;
import com.iam.cadastro.exception.ConflictException;
import com.iam.cadastro.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class PersonService {

    private final PersonRepository personRepository;
    private final LoginGeneratorService loginGenerator;

    public PersonService(PersonRepository personRepository, LoginGeneratorService loginGenerator) {
        this.personRepository = personRepository;
        this.loginGenerator = loginGenerator;
    }

    @Transactional
    public PersonResponse register(PersonRequest request) {
        if (personRepository.existsByCpf(request.getCpf())) {
            throw new ConflictException("CPF já cadastrado");
        }
        if (personRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("E-mail já cadastrado");
        }

        String login = loginGenerator.generate(request.getFullName().trim());

        Person person = Person.builder()
                .fullName(request.getFullName().trim())
                .cpf(request.getCpf())
                .email(request.getEmail().toLowerCase())
                .birthDate(request.getBirthDate())
                .zipCode(request.getZipCode())
                .street(request.getStreet())
                .number(request.getNumber())
                .complement(request.getComplement() == null || request.getComplement().isBlank() ? null : request.getComplement())
                .neighborhood(request.getNeighborhood())
                .city(request.getCity())
                .state(request.getState().toUpperCase())
                .login(login)
                .build();

        return PersonResponse.from(personRepository.save(person));
    }

}
