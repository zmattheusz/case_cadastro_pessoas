package com.iam.cadastro.service;

import com.iam.cadastro.domain.Person;
import com.iam.cadastro.dto.PersonRequest;
import com.iam.cadastro.dto.PersonResponse;
import com.iam.cadastro.exception.ConflictException;
import com.iam.cadastro.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonServiceTest {

    @Mock
    private PersonRepository personRepository;

    @Mock
    private LoginGeneratorService loginGenerator;

    private PersonService personService;

    @BeforeEach
    void setUp() {
        personService = new PersonService(personRepository, loginGenerator);
    }

    @Test
    @DisplayName("Deve lançar ConflictException quando CPF já está cadastrado")
    void shouldThrowConflictWhenCpfAlreadyExists() {
        PersonRequest request = buildValidRequest();
        when(personRepository.existsByCpf(request.getCpf())).thenReturn(true);

        assertThatThrownBy(() -> personService.register(request))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("CPF");

        // Não deve salvar nada se o CPF já existe
        verify(personRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve lançar ConflictException quando e-mail já está cadastrado")
    void shouldThrowConflictWhenEmailAlreadyExists() {
        PersonRequest request = buildValidRequest();
        when(personRepository.existsByCpf(any())).thenReturn(false);
        when(personRepository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> personService.register(request))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("mail");

        verify(personRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve cadastrar pessoa e retornar o login gerado")
    void shouldRegisterPersonAndReturnGeneratedLogin() {
        PersonRequest request = buildValidRequest();
        when(personRepository.existsByCpf(any())).thenReturn(false);
        when(personRepository.existsByEmail(any())).thenReturn(false);
        when(loginGenerator.generate(any())).thenReturn("mariasc");
        when(personRepository.save(any())).thenAnswer(invocation -> {
            Person person = invocation.getArgument(0);
            person.setId(UUID.randomUUID());
            person.setCreatedAt(LocalDateTime.now());
            return person;
        });

        PersonResponse response = personService.register(request);

        assertThat(response.getLogin()).isEqualTo("mariasc");
        assertThat(response.getFullName()).isEqualTo("Maria Silva Cardoso");
    }

    @Test
    @DisplayName("E-mail deve ser salvo em minúsculas")
    void emailShouldBeSavedLowercase() {
        PersonRequest request = buildValidRequest();
        request.setEmail("MARIA@EMAIL.COM");
        when(personRepository.existsByCpf(any())).thenReturn(false);
        when(personRepository.existsByEmail(any())).thenReturn(false);
        when(loginGenerator.generate(any())).thenReturn("mariasc");
        when(personRepository.save(any())).thenAnswer(inv -> {
            Person p = inv.getArgument(0);
            p.setId(UUID.randomUUID());
            p.setCreatedAt(LocalDateTime.now());
            return p;
        });

        PersonResponse response = personService.register(request);

        assertThat(response.getEmail()).isEqualTo("maria@email.com");
    }

    @Test
    @DisplayName("Estado deve ser salvo em maiúsculas")
    void stateShouldBeSavedUppercase() {
        PersonRequest request = buildValidRequest();
        request.setState("sp");
        when(personRepository.existsByCpf(any())).thenReturn(false);
        when(personRepository.existsByEmail(any())).thenReturn(false);
        when(loginGenerator.generate(any())).thenReturn("mariasc");
        when(personRepository.save(any())).thenAnswer(inv -> {
            Person p = inv.getArgument(0);
            p.setId(UUID.randomUUID());
            p.setCreatedAt(LocalDateTime.now());
            return p;
        });

        PersonResponse response = personService.register(request);

        assertThat(response.getState()).isEqualTo("SP");
    }

    @Test
    @DisplayName("Complemento vazio deve ser salvo como null")
    void emptyComplementShouldBeSavedAsNull() {
        PersonRequest request = buildValidRequest();
        request.setComplement("");
        when(personRepository.existsByCpf(any())).thenReturn(false);
        when(personRepository.existsByEmail(any())).thenReturn(false);
        when(loginGenerator.generate(any())).thenReturn("mariasc");
        when(personRepository.save(any())).thenAnswer(inv -> {
            Person p = inv.getArgument(0);
            p.setId(UUID.randomUUID());
            p.setCreatedAt(LocalDateTime.now());
            return p;
        });

        PersonResponse response = personService.register(request);

        assertThat(response.getComplement()).isNull();
    }

    private PersonRequest buildValidRequest() {
        PersonRequest req = new PersonRequest();
        req.setFullName("Maria Silva Cardoso");
        req.setCpf("529.982.247-25");
        req.setEmail("maria@email.com");
        req.setBirthDate(LocalDate.of(1990, 5, 15));
        req.setZipCode("01001-000");
        req.setStreet("Praca da Se");
        req.setNumber("1");
        req.setNeighborhood("Se");
        req.setCity("Sao Paulo");
        req.setState("SP");
        return req;
    }
}
