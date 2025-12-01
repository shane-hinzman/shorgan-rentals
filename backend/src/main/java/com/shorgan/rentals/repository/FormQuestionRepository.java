package com.shorgan.rentals.repository;

import com.shorgan.rentals.entity.FormQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FormQuestionRepository extends JpaRepository<FormQuestion, UUID> {

    List<FormQuestion> findByFormIdOrderByDisplayOrderAsc(UUID formId);

    void deleteByFormId(UUID formId);
}
