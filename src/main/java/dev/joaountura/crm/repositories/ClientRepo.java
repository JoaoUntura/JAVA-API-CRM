package dev.joaountura.crm.repositories;

import dev.joaountura.crm.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ClientRepo extends JpaRepository<Client, Integer> {

    Optional<Client>  findByExternalId(UUID uuid);
    void deleteByExternalId(UUID uuid);
}
