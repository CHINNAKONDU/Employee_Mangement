package com.springzboot.crud4Intermidate.Exceptions;

public class ResourceNotFoundException extends  RuntimeException {

    public ResourceNotFoundException(String message){
        super(message);
    }


}
