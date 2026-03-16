package com.deloitte.its.issue.exception;

public class UnauthorizedIssueCreationException extends RuntimeException {

    public UnauthorizedIssueCreationException(String message) {
        super(message);
    }
}