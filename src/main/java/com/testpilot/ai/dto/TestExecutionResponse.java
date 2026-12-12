package com.testpilot.ai.dto;

import java.time.LocalDateTime;

public class TestExecutionResponse {

    private Long id;
    private Long testCaseId;
    private String result;
    private String actualResult;
    private String comments;
    private LocalDateTime executedAt;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getTestCaseId() {
        return testCaseId;
    }
    public void setTestCaseId(Long testCaseId) {
        this.testCaseId = testCaseId;
    }

    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }

    public String getActualResult() {
        return actualResult;
    }
    public void setActualResult(String actualResult) {
        this.actualResult = actualResult;
    }

    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }

    public LocalDateTime getExecutedAt() {
        return executedAt;
    }
    public void setExecutedAt(LocalDateTime executedAt) {
        this.executedAt = executedAt;
    }
}
