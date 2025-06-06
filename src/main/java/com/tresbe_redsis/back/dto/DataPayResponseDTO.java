package com.tresbe_redsis.back.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * 
 * Class response
 * 
 * @author Paulo Perdomo
 * 
 */
@Data
@Setter
@Getter
@Schema(description = "Objeto encargado de administrar la la data del json response para su almacenamiento")
public class DataPayResponseDTO {
	
	@Schema(description = "Estado", example = "000")
	private String state;
	@Schema(description = "Mensaje", example = "COMPLETADO")
	private String message;
	@Schema(description = "Data", example = "test")
	private DataDTO data;

}
