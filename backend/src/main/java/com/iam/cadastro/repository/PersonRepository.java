package com.iam.cadastro.repository;

import com.iam.cadastro.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PersonRepository extends JpaRepository<Person, UUID> {

    boolean existsByLogin(String login);
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}
