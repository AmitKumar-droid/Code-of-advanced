package com.user.service.Exception;

import org.apache.logging.log4j.message.Message;

public class UserException extends RuntimeException{
    public UserException(){
        super("Resources not found");
    }
    public UserException(String message){
        super(message);
    }
}
