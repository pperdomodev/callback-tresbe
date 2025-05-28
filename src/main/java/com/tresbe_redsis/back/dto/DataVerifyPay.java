package com.tresbe_redsis.back.dto;

import lombok.Data;

@Data
public class DataVerifyPay {
	
	private String id;
    private String qrImage;
    private String expirationDate;
    private String status;
    private String description;
    private String amount;
    private String operationNumber;

}
