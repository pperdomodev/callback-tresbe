package com.tresbe_redsis.back.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;  
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
@Entity
@Table(name = "data_pay_bcp")
@Schema(description = "Entidad que representa un pago de QR Bcp")
public class DataPayEntityDTO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String idCorrelation;
	private Integer idBcp;
	private String serviceCode;
	private String businessCode;
	private String idQr;
	private String eif;
	private String account;
	private String amount;
	private String currency;
	private String gloss;
	private String receiverAccount;
	private String receiverName;
	private String receiverDocument;
	private String receiverBank;
	private String expirationDate;
	private String responseCode;
	private String status;
	private String request;
	private String requestDate;
	private String response;
	private String responseDate;
	private String responseAch;
	private String responseAchDate;
	private String state;
	private String correlationId;
	private String description;
	private Integer generateType;
	private String version;
	private String singleUse;
	private String operationNumber;
	private String enableBank;
	private String city;
	private String BranchOffice;
	private String teller;
	private String phoneNumber;

}
