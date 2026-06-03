package com.iam.cadastro.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

/*
 * DTO de entrada: representa o JSON que o front-end envia no POST /api/persons.
 * As anotações do Bean Validation são processadas pelo Spring antes de chegar no Service.
 * Se qualquer validação falhar, o GlobalExceptionHandler captura e retorna 400.
 */
@Data
public class PersonRequest {

    @NotBlank(message = "Nome é obrigatório")
    @Pattern(regexp = "^[a-zA-Z\\s]+$", message = "Nome não pode conter acentos, cedilha ou caracteres especiais")
    @Size(min = 2, max = 150, message = "Nome deve ter entre 2 e 150 caracteres")
    private String fullName;

    @NotBlank(message = "CPF é obrigatório")
    // Formato: 000.000.000-00
    @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF inválido. Use o formato 000.000.000-00")
    private String cpf;

    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "E-mail inválido")
    private String email;

    @NotNull(message = "Data de nascimento é obrigatória")
    @Past(message = "Data de nascimento deve ser uma data passada")
    private LocalDate birthDate;

    @NotBlank(message = "CEP é obrigatório")
    @Pattern(regexp = "\\d{5}-\\d{3}", message = "CEP inválido. Use o formato 00000-000")
    private String zipCode;

    @NotBlank(message = "Logradouro é obrigatório")
    private String street;

    @NotBlank(message = "Número é obrigatório")
    private String number;

    // Complemento é opcional — sem @NotBlank
    private String complement;

    @NotBlank(message = "Bairro é obrigatório")
    private String neighborhood;

    @NotBlank(message = "Cidade é obrigatória")
    private String city;

    @NotBlank(message = "Estado é obrigatório")
    @Size(min = 2, max = 2, message = "Estado deve ter 2 caracteres (ex: SP)")
    private String state;
}
