package com.tresbe_redsis.back.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Objeto encargado de administrar la la data del json response para la verificacion del pago")
public class DataVerifyPay {
	
	@Schema(description = "Id", example = "1232131")
	private String id;
	@Schema(description = "Image QR", example = "sdf5sdf54sd56f4sd56f4ds56fg4d56fg4")
    private String qrImage;
	@Schema(description = "Fecha de Expiracion", example = "25/12/2025")
    private String expirationDate;
	@Schema(description = "Estado", example = "P")
    private String status;
	@Schema(description = "Descripcion", example = "PROCESADO")
    private String description;
	@Schema(description = "Monto", example = "52.20")
    private String amount;
	@Schema(description = "Numero de Operacion", example = "12346798798")
    private String operationNumber;
	@Schema(description = "Codigo del banco que recibe", example = "BCP")
    private String receiverBank;

}
