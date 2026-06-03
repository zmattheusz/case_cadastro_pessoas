package com.iam.cadastro.service;

import com.iam.cadastro.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

@Service
public class LoginGeneratorService {

    private static final int LOGIN_LENGTH = 7;
    private final PersonRepository personRepository;

    public LoginGeneratorService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public String generate(String fullName) {
        List<String> tokens = tokenize(fullName);
        List<String> candidates = buildCandidates(tokens);

        return candidates.stream()
                .filter(c -> c.length() == LOGIN_LENGTH)
                .filter(c -> !personRepository.existsByLogin(c))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Nao foi possivel gerar um login unico para: " + fullName));
    }

    private List<String> tokenize(String fullName) {
        String normalized = Normalizer.normalize(fullName, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase()
                .replaceAll("[^a-z\\s]", "")
                .trim();

        List<String> tokens = new ArrayList<>();
        for (String token : normalized.split("\\s+")) {
            if (!token.isBlank()) tokens.add(token);
        }
        return tokens;
    }

    /*
     * Fase 1: todas as combinações par-a-par entre tokens que somem LOGIN_LENGTH.
     * Fase 2: janela deslizante sobre o nome completo concatenado (fallback exaustivo).
     */
    private List<String> buildCandidates(List<String> tokens) {
        List<String> candidates = new ArrayList<>();

        for (int i = 0; i < tokens.size(); i++) {
            for (int j = 0; j < tokens.size(); j++) {
                if (i == j) continue;
                String t1 = tokens.get(i);
                String t2 = tokens.get(j);

                for (int left = 1; left < LOGIN_LENGTH; left++) {
                    int right = LOGIN_LENGTH - left;
                    if (left <= t1.length() && right <= t2.length()) {
                        candidates.add(t1.substring(0, left) + t2.substring(0, right));
                    }
                }
            }
        }

        String full = String.join("", tokens);
        if (full.length() >= LOGIN_LENGTH) {
            for (int i = 0; i <= full.length() - LOGIN_LENGTH; i++) {
                candidates.add(full.substring(i, i + LOGIN_LENGTH));
            }
        }

        return candidates;
    }
}
