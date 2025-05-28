package com.tresbe_redsis.back.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class DataPayRequestDTO {
	
	private String idCorrelation;
	private Integer id;
	private String serviceCode;
	private String businessCode;
	private String idQr;
	private String eif;
	private String account;
	private BigDecimal amount;
	private String currency;
	private String gloss;
	private String receiverAccount;
	private String receiverName;
	private String receiverBank;
	private String receiverDocument;
	private String expirationDate;
	private String responseCode;
	private String status;
	private String request;
	private String requestDate;
	private String response;
	private String responseDate;
	private String responseAch;
	private String responseAchDate;
	private boolean state;
	private String correlationId;
	private String description;
	private Integer generateType;
	private String version;
	private boolean singleUse;
	private String operationNumber;
	private String enableBank;
	private String city;
	private String branchOffice;
	private String teller;
	private String phoneNumber;
	private List<CollectorsDTO> collectors;

}
