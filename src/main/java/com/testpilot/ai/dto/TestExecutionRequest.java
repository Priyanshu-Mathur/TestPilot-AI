package com.testpilot.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class TestExecutionRequest {

    @NotBlank(message = "Result cannot be empty")
    @Pattern(regexp = "PASS|FAIL|BLOCKED", message = "Result must be PASS, FAIL or BLOCKED")
    private String result;
    private String actualResult;
    private String comments;

    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getActualResult() {
        return actualResult;
    }
    public void setActualResult(String actualResult) {
        this.actualResult = actualResult;
    }

    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
}
