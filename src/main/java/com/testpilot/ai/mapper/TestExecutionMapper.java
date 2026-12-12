package com.testpilot.ai.mapper;

import com.testpilot.ai.dto.TestExecutionResponse;
import com.testpilot.ai.entity.TestExecution;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TestExecutionMapper {

    @Mapping(source = "testCase.id", target = "testCaseId")
    TestExecutionResponse toResponse(TestExecution testExecution);
}
