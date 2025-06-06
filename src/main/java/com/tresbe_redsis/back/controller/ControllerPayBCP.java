package com.tresbe_redsis.back.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tresbe_redsis.back.dto.DataDTO;
import com.tresbe_redsis.back.dto.DataPayRequestDTO;
import com.tresbe_redsis.back.dto.DataPayResponseDTO;
import com.tresbe_redsis.back.dto.DataVerifyPay;
import com.tresbe_redsis.back.dto.DataVerifyPayResponse;
import com.tresbe_redsis.back.entity.DataPayEntityDTO;
import com.tresbe_redsis.back.exceptions.PayNotFoundExceptions;
import com.tresbe_redsis.back.repository.DataPayRepository;
import com.tresbe_redsis.back.service.QueryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;



/**
 * Class Controller
 * 
 * @author Paulo Perdomo
 * 
 */
@RestController
@RequestMapping("/api/bcp")
@Tag(name = "Controlador para Servicios", description = "Operaciones relacionadas con el registro del pago del QR y consultas del pago")
public class ControllerPayBCP {
	
	@Autowired
	private DataPayRepository repositoryDataPay;
	
	@Autowired
	private QueryService service;
	
	@GetMapping("/consult/{id}")
	@Operation(summary = "Obtener registro de pago por ID de QR", description = "Retorna un json con la informacion del pago")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro encontrado"),
            @ApiResponse(responseCode = "404", description = "Registro no encontrado")
    })
	public ResponseEntity<DataVerifyPayResponse> getStatusQRById(@PathVariable String id) {
		
		DataVerifyPayResponse response = new DataVerifyPayResponse();
		
		try {
			DataPayEntityDTO entityData = service.getStatusQr(Integer.parseInt(id));
            
			DataVerifyPay data = new DataVerifyPay();
			
			data.setAmount(entityData.getAmount());
			data.setStatus(entityData.getStatus());
			data.setId(entityData.getId()+"");
			data.setOperationNumber(entityData.getOperationNumber());
			data.setDescription(entityData.getDescription());
			
			response.setMessage("COMPLETADO");
			response.setData(data);
			response.setState(entityData.getResponseCode());
            
            return ResponseEntity.ok(response); // HTTP 200
        } catch (PayNotFoundExceptions ex) {
        	
        	response.setMessage("NOT FOUND");
			response.setData(null);
			response.setState("-1");
            
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response); // HTTP 404
        }
		
	}
	
	@PostMapping("/process")
	@Operation(summary = "Registro de pago de QR BCP", description = "Retorna un json con la informacion de exito")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Registro creado con exito"),
            @ApiResponse(responseCode = "404", description = "Registro con error")
    })
	public DataPayResponseDTO processCallPay(@RequestBody DataPayRequestDTO request) {
		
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
		
		repositoryDataPay.save(entity);
		
		DataPayResponseDTO response = new DataPayResponseDTO();
		
		DataDTO data = new DataDTO();
		data.setId(request.getId()+"");
		
		response.setMessage("COMPLETADO");
		response.setData(data);
		response.setState("000");
		
		
		
		return response;
		
	}
	

}
