package com.tresbe_redsis.back.dto;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * Class data pay request
 * 
 * @author Paulo Perdomo
 */
@Data
@Setter
@Getter
@Schema(description = "Objeto encargado de administrar la la data del json request para su almacenamiento")
public class DataPayRequestDTO {
	
	@Schema(description = "idCorrelation", example = "12345")
	private String idCorrelation;
	@Schema(description = "Id de la transaccion", example = "1525256")
	private Integer id;
	@Schema(description = "codigo del servicio", example = "123")
	private String serviceCode;
	@Schema(description = "Codigo del negocio", example = "12345")
	private String businessCode;
	@Schema(description = "Id del Qr", example = "1000000525222555")
	private String idQr;
	@Schema(description = "eif", example = "12345")
	private String eif;
	@Schema(description = "Cuenta", example = "25-12345-2565")
	private String account;
	@Schema(description = "Monto", example = "12.52")
	private BigDecimal amount;
	@Schema(description = "Moneda", example = "BOB")
	private String currency;
	@Schema(description = "Glosa - Mensaje", example = "QR de Tresbe")
	private String gloss;
	@Schema(description = "Cuenta que recibe", example = "25-225225-5822")
	private String receiverAccount;
	@Schema(description = "Nombre de quien recibe", example = "Test")
	private String receiverName;
	@Schema(description = "Banco que recibe", example = "BCP")
	private String receiverBank;
	@Schema(description = "Documento que recibe", example = "1125895")
	private String receiverDocument;
	@Schema(description = "Fecha de vencimiento", example = "12/25/2025")
	private String expirationDate;
	@Schema(description = "Codigo de respuesta", example = "200")
	private String responseCode;
	@Schema(description = "Estatus", example = "P")
	private String status;
	@Schema(description = "Peticion", example = "12345")
	private String request;
	@Schema(description = "Fecha de peticion", example = "12/25/2025")
	private String requestDate;
	@Schema(description = "Respuesta", example = "12345")
	private String response;
	@Schema(description = "Fecha de la respuesta", example = "12/25/2025")
	private String responseDate;
	@Schema(description = "Respuesta ACH", example = "12345")
	private String responseAch;
	@Schema(description = "Fecha de respuesta ACH", example = "25/12/2025")
	private String responseAchDate;
	@Schema(description = "Estado", example = "PROCESADO")
	private boolean state;
	@Schema(description = "Id de correccion del QR", example = "12646546794954546")
	private String correlationId;
	@Schema(description = "Descripcion", example = "PROCESADO")
	private String description;
	@Schema(description = "Tipo de Garantia", example = "12345")
	private Integer generateType;
	@Schema(description = "Version", example = "12345")
	private String version;
	@Schema(description = "Si es uso simple el QR", example = "true")
	private boolean singleUse;
	@Schema(description = "Numero de Operacion", example = "12345")
	private String operationNumber;
	@Schema(description = "Banco Habilitado", example = "BCP")
	private String enableBank;
	@Schema(description = "Ciudad", example = "La Paz")
	private String city;
	@Schema(description = "Oficina del Banco", example = "La Paz")
	private String branchOffice;
	@Schema(description = "Vendedor", example = "Test")
	private String teller;
	@Schema(description = "Numero de telefono", example = "12345")
	private String phoneNumber;
	@Schema(description = "Collector", example = "12345")
	private List<CollectorsDTO> collectors;

}
