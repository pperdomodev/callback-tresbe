package com.tresbe_redsis.back.exceptions;

import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PayNotFoundExceptions extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public PayNotFoundExceptions(String mensaje) {
        super(mensaje);
    }

}
