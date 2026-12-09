package com.testpilot.ai.service;

import com.testpilot.ai.dto.TestCaseRequest;
import com.testpilot.ai.dto.TestCaseResponse;
import com.testpilot.ai.entity.Requirement;
import com.testpilot.ai.entity.TestCase;
import com.testpilot.ai.exception.ResourceNotFoundException;
import com.testpilot.ai.mapper.TestCaseMapper;
import com.testpilot.ai.repository.RequirementRepository;
import com.testpilot.ai.repository.TestCaseRepository;
import com.testpilot.ai.user.User;
import com.testpilot.ai.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestCaseService {

    private final TestCaseRepository testCaseRepository;
    private final RequirementRepository requirementRepository;
    private final TestCaseMapper testCaseMapper;
    private final UserRepository userRepository;

    public TestCaseService(TestCaseRepository testCaseRepository, RequirementRepository requirementRepository,
                           TestCaseMapper testCaseMapper, UserRepository userRepository){
        this.testCaseRepository = testCaseRepository;
        this.requirementRepository = requirementRepository;
        this.testCaseMapper = testCaseMapper;
        this.userRepository = userRepository;
    }

    public TestCaseResponse createTestCase(Long requirementId, TestCaseRequest request, String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Requirement requirement = requirementRepository
                .findByIdAndUserId(requirementId,user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Requirement not found"));
        TestCase testCase = testCaseMapper.toEntity(request);
        testCase.setRequirement(requirement);
        TestCase savedTestCase = testCaseRepository.save(testCase);
        return testCaseMapper.toResponse(savedTestCase);
    }

    public List<TestCaseResponse> getTestCases(Long requirementId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Requirement requirement = requirementRepository
                .findByIdAndUserId(requirementId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Requirement not found"));
        List<TestCase> testCases = testCaseRepository
                .findByRequirement_IdAndRequirement_User_Id(requirement.getId(), user.getId());
        return testCases.stream().map(testCaseMapper::toResponse).toList();
    }

    public TestCaseResponse getSingleTestCase(Long requirementId, Long testCaseId, String email){
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        TestCase testCase = testCaseRepository.findByIdAndRequirement_IdAndRequirement_User_Id(
                testCaseId,requirementId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Test case not found"));
        return testCaseMapper.toResponse(testCase);
    }

    public TestCaseResponse updateTestCase(Long requirementId, Long testCaseId, TestCaseRequest request, String email)
    {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        TestCase testCase = testCaseRepository
                .findByIdAndRequirement_IdAndRequirement_User_Id(
                        testCaseId,
                        requirementId,
                        user.getId()
                ).orElseThrow(() -> new ResourceNotFoundException("Test case not found"));
        testCaseMapper.updateTestCaseFromRequest(request, testCase);
        TestCase updatedTestCase = testCaseRepository.save(testCase);
        return testCaseMapper.toResponse(updatedTestCase);
    }

    public void deleteTestCase(Long requirementId, Long testCaseId, String email){
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        TestCase testCase = testCaseRepository.findByIdAndRequirement_IdAndRequirement_User_Id(
                testCaseId,requirementId,user.getId()
        ).orElseThrow(() -> new ResourceNotFoundException("Test case not found"));

        testCaseRepository.delete(testCase);
    }

}
