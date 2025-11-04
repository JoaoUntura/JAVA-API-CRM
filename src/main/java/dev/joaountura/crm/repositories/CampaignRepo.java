package dev.joaountura.crm.repositories;

import dev.joaountura.crm.models.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CampaignRepo extends JpaRepository<Campaign, Integer> {

    Optional<Campaign> findByExternalId(UUID externalId);

}
