package dev.joaountura.crm.repositories;

import dev.joaountura.crm.models.FormResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormResponseRepo extends JpaRepository<FormResponse, Integer> {
}
