package com.testpilot.ai.repository;

import com.testpilot.ai.entity.TestExecution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestExecutionRepository extends JpaRepository<TestExecution, Long> {

}
