package com.tresbe_redsis.back.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tresbe_redsis.back.entity.DataPayEntityDTO;
import com.tresbe_redsis.back.exceptions.PayNotFoundExceptions;
import com.tresbe_redsis.back.repository.DataPayRepository;

@Service
public class QueryService {
	
	@Autowired
	private DataPayRepository repository;
	
	public DataPayEntityDTO getStatusQr(Integer id) {
		
		DataPayEntityDTO entity = repository.getStatusQRById(id);
		
		if(entity == null) {
			throw new PayNotFoundExceptions("No se encontró el pago con ID: " + id);
		}
		
		
		return entity;
	}

}
