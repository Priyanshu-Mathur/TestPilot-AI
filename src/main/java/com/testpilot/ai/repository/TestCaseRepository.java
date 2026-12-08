package com.testpilot.ai.repository;

import com.testpilot.ai.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    List<TestCase> findByRequirement_IdAndRequirement_User_Id(Long requirementId, Long userId);
    Optional<TestCase> findByIdAndRequirement_IdAndRequirement_User_Id(Long testCaseId, Long requirementId, Long userId);
}
