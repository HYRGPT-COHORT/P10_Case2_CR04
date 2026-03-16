package com.deloitte.its.project.exception;


public class DuplicateProjectException extends RuntimeException
{
    public DuplicateProjectException(String message)
    {
        super(message);
    }
}