package dev.joaountura.crm.repositories;

import dev.joaountura.crm.models.CampaignMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignMetricRepo extends JpaRepository<CampaignMetric, Integer> {
}
