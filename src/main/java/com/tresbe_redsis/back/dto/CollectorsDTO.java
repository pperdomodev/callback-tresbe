package com.tresbe_redsis.back.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * Class collector
 * 
 * @author Paulo Perdomo
 * 
 */
@Data
@Schema(description = "Objeto encargado de administrar la informacion del collector")
public class CollectorsDTO {
	
	@Schema(description = "Nombre", example = "test")
	private String name;
	@Schema(description = "Parametro", example = "test")
	private String parameter;
	@Schema(description = "Descripcion", example = "test")
	private String value;
	
}
