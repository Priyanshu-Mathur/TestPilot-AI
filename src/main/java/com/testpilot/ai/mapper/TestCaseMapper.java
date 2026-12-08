package com.testpilot.ai.mapper;

import com.testpilot.ai.dto.TestCaseRequest;
import com.testpilot.ai.dto.TestCaseResponse;
import com.testpilot.ai.entity.TestCase;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TestCaseMapper {

    @Mapping(source = "requirement.id", target = "requirementId")
    TestCaseResponse toResponse(TestCase testCase);

    @Mapping(target = "requirement", ignore = true)
    TestCase toEntity(TestCaseRequest request);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateTestCaseFromRequest(TestCaseRequest request, @MappingTarget TestCase testCase);

}
