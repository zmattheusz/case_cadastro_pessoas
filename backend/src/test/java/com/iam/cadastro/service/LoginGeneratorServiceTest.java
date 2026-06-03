package com.iam.cadastro.service;

import com.iam.cadastro.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoginGeneratorServiceTest {

    @Mock
    private PersonRepository personRepository;

    private LoginGeneratorService service;

    @BeforeEach
    void setUp() {
        service = new LoginGeneratorService(personRepository);
        // Por padrão, nenhum login está ocupado
        when(personRepository.existsByLogin(any())).thenReturn(false);
    }

    @Test
    @DisplayName("Login deve ter exatamente 7 caracteres")
    void loginShouldHaveExactlySevenCharacters() {
        String login = service.generate("Maria Silva Santos");
        assertThat(login).hasSize(7);
    }

    @Test
    @DisplayName("Login deve conter apenas letras minúsculas de a-z")
    void loginShouldContainOnlyLowercaseLetters() {
        String login = service.generate("Joao Pedro Lima");
        assertThat(login).matches("[a-z]{7}");
    }

    @Test
    @DisplayName("Login não deve conter espaços")
    void loginShouldNotContainSpaces() {
        String login = service.generate("Ana Clara Souza");
        assertThat(login).doesNotContain(" ");
    }

    @Test
    @DisplayName("Nome com acentos deve gerar login válido sem acentos")
    void accentedNameShouldGenerateValidLogin() {
        // O algoritmo normaliza acentos antes de gerar
        String login = service.generate("João Pedro Lima");
        assertThat(login).matches("[a-z]{7}");
    }

    @Test
    @DisplayName("Login deve ser derivado de letras do nome da pessoa")
    void loginShouldBeDerivedFromPersonName() {
        String login = service.generate("Joao Pedro Lima");
        // O login deve conter letras que aparecem no nome normalizado
        String normalizedName = "joaopedrolima";
        for (char c : login.toCharArray()) {
            assertThat(normalizedName).contains(String.valueOf(c));
        }
    }

    @Test
    @DisplayName("Quando login já existe, deve gerar uma alternativa")
    void whenLoginExistsShouldGenerateAlternative() {
        // Simula que o primeiro candidato gerado já está ocupado
        when(personRepository.existsByLogin(any()))
                .thenReturn(true)   // primeira tentativa: ocupado
                .thenReturn(false); // segunda tentativa: livre

        String login = service.generate("Maria Silva Santos");

        assertThat(login).hasSize(7).matches("[a-z]+");
    }

    @Test
    @DisplayName("Nomes diferentes devem gerar logins diferentes")
    void differentNamesShouldGenerateDifferentLogins() {
        String login1 = service.generate("Maria Silva Santos");
        String login2 = service.generate("Carlos Eduardo Lima");
        assertThat(login1).isNotEqualTo(login2);
    }

    @Test
    @DisplayName("Mesmo nome sempre gera os mesmos candidatos (determinístico)")
    void sameNameShouldAlwaysProduceSameCandidates() {
        String login1 = service.generate("Lucas Henrique Prado");
        // Reinicia o mock com nenhum login ocupado
        when(personRepository.existsByLogin(any())).thenReturn(false);
        String login2 = service.generate("Lucas Henrique Prado");

        assertThat(login1).isEqualTo(login2);
    }

    @Test
    @DisplayName("Nome com espaços extras deve ser tratado corretamente")
    void nameWithExtraSpacesShouldBeHandled() {
        String login = service.generate("  Ana   Clara   Souza  ");
        assertThat(login).hasSize(7).matches("[a-z]+");
    }
}
