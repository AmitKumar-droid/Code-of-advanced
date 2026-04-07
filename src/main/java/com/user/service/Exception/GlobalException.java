package com.user.service.Exception;

import com.user.service.ApiException.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalException {
    @ExceptionHandler(UserException.class)
    ResponseEntity<ApiException> handlerUserException(UserException ex){
       String message= ex.getMessage();
        ApiException exception=ApiException.builder().message(message).success(true).httpStatus(HttpStatus.NOT_FOUND.name()).build() ;
      return new ResponseEntity<>(exception, HttpStatus.NOT_FOUND);

    }
}
