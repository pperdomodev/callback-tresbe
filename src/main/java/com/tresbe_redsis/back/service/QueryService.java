package com.tresbe_redsis.back.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tresbe_redsis.back.dto.DataDTO;
import com.tresbe_redsis.back.dto.DataPayRequestDTO;
import com.tresbe_redsis.back.dto.DataPayResponseDTO;
import com.tresbe_redsis.back.entity.DataPayEntityDTO;
import com.tresbe_redsis.back.exceptions.PayNotFoundExceptions;
import com.tresbe_redsis.back.repository.DataPayRepository;

@Service
public class QueryService {

	@Autowired
	private DataPayRepository repository;

	public DataPayEntityDTO getStatusQr(Integer id) {

		DataPayEntityDTO entity = repository.getStatusQRById(id);

		if (entity == null) {
			throw new PayNotFoundExceptions("No se encontró el pago con ID: " + id);
		}

		return entity;
	}

	public DataPayResponseDTO save(DataPayRequestDTO request) {

		DataPayEntityDTO entity = new DataPayEntityDTO();

		entity.setId(null);
		entity.setAccount(request.getAccount());
		entity.setAmount(request.getAmount().toString());
		entity.setBranchOffice(request.getBranchOffice());
		entity.setBusinessCode(request.getBusinessCode());
		entity.setCity(request.getCity());
		entity.setCorrelationId(request.getCorrelationId());
		entity.setCurrency(request.getCurrency());
		entity.setDescription(request.getDescription());
		entity.setEif(request.getEif());
		entity.setEnableBank(request.getEnableBank());
		entity.setExpirationDate(request.getExpirationDate());
		entity.setGenerateType(request.getGenerateType());
		entity.setGloss(request.getGloss());
		entity.setIdBcp(request.getId());
		entity.setIdCorrelation(request.getIdCorrelation());
		entity.setIdQr(request.getIdQr());
		entity.setOperationNumber(request.getOperationNumber());
		entity.setPhoneNumber(request.getPhoneNumber());
		entity.setReceiverAccount(request.getReceiverAccount());
		entity.setReceiverDocument(request.getReceiverDocument());
		entity.setReceiverName(request.getReceiverName());
		entity.setRequest(request.getRequest());
		entity.setRequestDate(request.getRequestDate());
		entity.setResponse(request.getResponse());
		entity.setResponseAch(request.getResponseAch());
		entity.setResponseAchDate(request.getResponseAchDate());
		entity.setResponseCode(request.getResponseCode());
		entity.setResponseDate(request.getResponseDate());
		entity.setServiceCode(request.getServiceCode());
		entity.setState(request.isState() ? "T" : "F");
		entity.setStatus(request.getStatus());
		entity.setTeller(request.getTeller());
		entity.setVersion(request.getVersion());
		entity.setReceiverBank(request.getReceiverBank());
		entity.setSingleUse(request.isSingleUse() ? "T" : "F");

		DataPayResponseDTO response = new DataPayResponseDTO();

		if (entity.getIdBcp() != null && !repository.findByIdBcp(entity.getIdBcp())) {

			repository.save(entity);

			DataDTO data = new DataDTO();
			data.setId(request.getId() + "");

			response.setMessage("COMPLETADO");
			response.setData(data);
			response.setState("000");

		} else {

			DataDTO data = new DataDTO();
			data.setId(request.getId() + "");

			response.setMessage("QR Ya Registrado");
			response.setData(data);
			response.setState("004");

		}

		return response;
	}

}
