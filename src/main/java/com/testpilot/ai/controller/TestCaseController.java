package com.testpilot.ai.controller;

import com.testpilot.ai.dto.TestCaseRequest;
import com.testpilot.ai.dto.TestCaseResponse;
import com.testpilot.ai.service.TestCaseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TestCaseController {

    private final TestCaseService testCaseService;

    public TestCaseController(TestCaseService testCaseService){
        this.testCaseService = testCaseService;
    }

    @PostMapping("/requirements/{requirementId}/test-cases")
    public ResponseEntity<TestCaseResponse> createTestCase(@PathVariable Long requirementId,
                                                           @Valid @RequestBody TestCaseRequest request,
                                                           @AuthenticationPrincipal String email){
        TestCaseResponse response = testCaseService.createTestCase(requirementId, request, email);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/requirements/{requirementId}/test-cases")
    public ResponseEntity<List<TestCaseResponse>> getTestCases(
            @PathVariable Long requirementId,
            @AuthenticationPrincipal String email
    ) {
        List<TestCaseResponse> response = testCaseService.getTestCases(requirementId, email);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/requirements/{requirementId}/test-cases/{testCaseId}")
    public ResponseEntity<TestCaseResponse> getSingleTestCase(
                                                         @PathVariable Long requirementId,
                                                         @PathVariable Long testCaseId,
                                                         @AuthenticationPrincipal String email)
    {
        TestCaseResponse response = testCaseService.getSingleTestCase(requirementId,testCaseId,email);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/requirements/{requirementId}/test-cases/{testCaseId}")
    public ResponseEntity<TestCaseResponse> updateTestCase(@PathVariable Long requirementId,
                                                           @PathVariable Long testCaseId,
                                                           @Valid @RequestBody TestCaseRequest request,
                                                           @AuthenticationPrincipal String email)
    {
        TestCaseResponse response = testCaseService.updateTestCase(requirementId, testCaseId, request, email);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/requirements/{requirementId}/test-cases/{testCaseId}")
    public ResponseEntity<Void> deleteTestCase(@PathVariable Long requirementId,
                                               @PathVariable Long testCaseId,
                                               @AuthenticationPrincipal String email)
    {
        testCaseService.deleteTestCase(requirementId,testCaseId,email);
        return ResponseEntity.noContent().build();
    }
}
