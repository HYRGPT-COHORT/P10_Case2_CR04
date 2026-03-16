package com.deloitte.its.user.exception;

public class UserNotFoundException extends RuntimeException
{
   public UserNotFoundException(String message)
    {

        super(message);
    }
}