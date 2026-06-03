package com.iam.cadastro.dto;

import com.iam.cadastro.domain.Person;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/*
 * DTO de saída: o que a API retorna após um cadastro bem-sucedido.
 * Nunca expor a entidade Person diretamente — o DTO controla
 * exatamente quais campos o cliente vê.
 */
@Data
@Builder
public class PersonResponse {

    private UUID id;
    private String fullName;
    private String cpf;
    private String email;
    private LocalDate birthDate;
    private String zipCode;
    private String street;
    private String number;
    private String complement;
    private String neighborhood;
    private String city;
    private String state;
    private String login;           // O campo mais importante — login gerado
    private LocalDateTime createdAt;

    // Converte Person (entidade) → PersonResponse (DTO de saída)
    // Mantém a lógica de mapeamento aqui, perto do DTO
    public static PersonResponse from(Person person) {
        return PersonResponse.builder()
                .id(person.getId())
                .fullName(person.getFullName())
                .cpf(person.getCpf())
                .email(person.getEmail())
                .birthDate(person.getBirthDate())
                .zipCode(person.getZipCode())
                .street(person.getStreet())
                .number(person.getNumber())
                .complement(person.getComplement())
                .neighborhood(person.getNeighborhood())
                .city(person.getCity())
                .state(person.getState())
                .login(person.getLogin())
                .createdAt(person.getCreatedAt())
                .build();
    }
}
