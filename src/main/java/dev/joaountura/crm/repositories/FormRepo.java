package dev.joaountura.crm.repositories;

import dev.joaountura.crm.models.Form;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FormRepo extends JpaRepository<Form, Integer> {
    Optional<Form> findByExternalId(UUID externalId);
}
