package com.testpilot.ai.repository;

import com.testpilot.ai.entity.Requirement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RequirementRepository extends JpaRepository<Requirement, Long> {

    List<Requirement> findByUser_Id(Long userId);
    Optional<Requirement> findByIdAndUserId(Long id, Long userId);
}
