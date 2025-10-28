package com.springboot.restfullservices.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(){
        System.out.println("The required is not found");
    }

    public ResourceNotFoundException(String message){
        super(message);

    }
}
