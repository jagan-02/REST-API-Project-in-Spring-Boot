package com.api.exception;

public class NotFound extends RuntimeException{
    public NotFound(String msg){
        super(msg);
    }
}
