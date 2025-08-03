package dev.sba.codingburossibackend.repositories;

import dev.sba.codingburossibackend.model.Credential;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CredentialRepository extends JpaRepository<Credential, Long> {
}
