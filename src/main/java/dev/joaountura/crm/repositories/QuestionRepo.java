package dev.joaountura.crm.repositories;

import dev.joaountura.crm.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    Question findReferenceById(Integer integer);
}
