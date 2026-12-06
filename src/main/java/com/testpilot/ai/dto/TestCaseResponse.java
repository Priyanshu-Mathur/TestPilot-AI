package com.testpilot.ai.dto;

public class TestCaseResponse {

    private Long id;
    private String title;
    private String steps;
    private String expectedResult;
    private String priority;
    private String status;
    private Long requirementId;

    public TestCaseResponse(){
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getSteps() {
        return steps;
    }
    public void setSteps(String steps) {
        this.steps = steps;
    }

    public String getExpectedResult() {
        return expectedResult;
    }
    public void setExpectedResult(String expectedResult) {
        this.expectedResult = expectedResult;
    }

    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public Long getRequirementId() {
        return requirementId;
    }
    public void setRequirementId(Long requirementId) {
        this.requirementId = requirementId;
    }
}
